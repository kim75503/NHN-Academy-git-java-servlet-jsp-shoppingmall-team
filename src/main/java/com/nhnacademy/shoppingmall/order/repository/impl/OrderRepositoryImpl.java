package com.nhnacademy.shoppingmall.order.repository.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderStatus;
import com.nhnacademy.shoppingmall.order.dto.CheckoutItemDto;
import com.nhnacademy.shoppingmall.order.repository.OrderRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {
    private final DataSource dataSource;
    @Override
    public int save(Order order) {
        String sql = "insert into Orders (order_number, order_status, user_id, total_amount,saved_point, ordered_at) values (?, ?, ?, ?, ?, ?)";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try(PreparedStatement psmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            psmt.setString(1, order.getOrderNumber());
            psmt.setString(2, order.getOrderStatus().name());
            psmt.setString(3, order.getUserId());
            psmt.setInt(4, order.getTotalAmount());
            psmt.setInt(5, order.getSavedPoint());
            psmt.setObject(6, order.getOrderedAt());

            int result = psmt.executeUpdate();

            try (ResultSet rs = psmt.getGeneratedKeys()){
                if(rs.next()) {
                    order.setOrderId(rs.getLong(1));
                }
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public Optional<Order> findById(Long orderId) {
        String sql = "select * from Orders where order_id = ?";

        Connection conn = DataSourceUtils.getConnection(dataSource);

        try(PreparedStatement psmt = conn.prepareStatement(sql)) {
            psmt.setLong(1, orderId);

            try(ResultSet rs = psmt.executeQuery()) {
                if(rs.next()) {
                    return Optional.of(recordToOrder(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return Optional.empty();
    }

    @Override
    public Page<Order> findAllByUserId(String userId, OrderStatus status, int page, int pageSize) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        int offset = (page - 1) * pageSize;
        List<Order> orders = new ArrayList<>();
        long totalCount = 0;

        String sql = "select * from Orders where user_id = ?";
        if (status != null) {
            sql += " and order_status = ?";
        }
        sql += " order by ordered_at desc limit ? offset ?";

        String countSql = "select count(*) from Orders where user_id = ?";
        if (status != null) {
            countSql += " and order_status = ?";
        }

        try {
            try (PreparedStatement psmt = conn.prepareStatement(sql)) {
                int idx = 1;
                psmt.setString(idx++, userId);
                if (status != null) {
                    psmt.setString(idx++, status.name());
                }
                psmt.setInt(idx++, pageSize);
                psmt.setInt(idx, offset);
                try (ResultSet rs = psmt.executeQuery()) {
                    while (rs.next()) {
                        orders.add(recordToOrder(rs));
                    }
                }
            }
            try (PreparedStatement psmt = conn.prepareStatement(countSql)) {
                int idx = 1;
                psmt.setString(idx++, userId);
                if (status != null) {
                    psmt.setString(idx, status.name());
                }
                try (ResultSet rs = psmt.executeQuery()) {
                    if (rs.next()) {
                        totalCount = rs.getLong(1);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return new Page<>(orders, totalCount);
    }

    @Override
    public Page<Order> findAll(OrderStatus status, int page, int size) {
        StringBuilder sql = new StringBuilder("select * from Orders");
        if (status != null) {
            sql.append(" where order_status = ?");
        }
        sql.append(" order by ordered_at desc limit ? offset ?");

        StringBuilder countSql = new StringBuilder("select count(*) from Orders");
        if (status != null) {
            countSql.append(" where order_status = ?");
        }

        Connection conn = DataSourceUtils.getConnection(dataSource);
        List<Order> content = new ArrayList<>();
        long total = 0;

        try {
            try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
                int paramIdx = 1;
                if (status != null) {
                    ps.setString(paramIdx++, status.name());
                }
                ps.setInt(paramIdx++, size);
                ps.setInt(paramIdx, (page - 1) * size);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        content.add(recordToOrder(rs));
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(countSql.toString())) {
                if (status != null) {
                    ps.setString(1, status.name());
                }
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        total = rs.getLong(1);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }

        return new Page<>(content, total);
    }

    @Override
    public int updateStatus(Long orderId, String status) {
        String sql = "update Orders set order_status = ? where order_id = ?";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement psmt = conn.prepareStatement(sql)) {
            psmt.setString(1, status);
            psmt.setLong(2, orderId);

            return psmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public List<CheckoutItemDto> getCheckoutItems(List<Integer> productIds) {
        if(productIds == null || productIds.isEmpty()) {
            return Collections.emptyList();
        }

        String placeholders = productIds.stream()
                .map(id -> "?")
                .collect(Collectors.joining(","));

        String sql = "select product_id, product_name, product_price, thumb_image " +
                "from Products " +
                "where product_id in (" + placeholders + ")";

        List<CheckoutItemDto> checkoutItems = new ArrayList<>();

        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            for (int i = 0; i < productIds.size(); i++) {
                ps.setInt(i + 1, productIds.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    checkoutItems.add(new CheckoutItemDto(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            0,
                            rs.getString("thumb_image")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("상품 정보 조회 중 오류 발생", e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }

        return checkoutItems;
    }

    @Override
    public Optional<Order> findByOrderNumber(String orderNumber) {
        String sql = "select * from Orders where order_number = ?";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try(PreparedStatement psmt = conn.prepareStatement(sql)) {
            psmt.setString(1, orderNumber);

            try(ResultSet rs = psmt.executeQuery()) {
                if(rs.next()) {
                    return Optional.of(recordToOrder(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return Optional.empty();
    }

    @Override
    public int countTodayOrders() {
        String sql = "select count(*) from Orders where date(ordered_at) = CURRENT_DATE";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return 0;
    }

    @Override
    public long sumTodaySalesAmount() {
        String sql = "select sum(total_amount) from Orders where date(ordered_at) = CURRENT_DATE";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getLong(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return 0L;
    }

    @Override
    public List<Order> getRecentOrders(int limit) {
        String sql = "select * from Orders order by ordered_at desc LIMIT ?";
        List<Order> orders = new ArrayList<>();
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order order = new Order();
                    order.setOrderId(rs.getLong("order_id"));
                    order.setUserId(rs.getString("user_id"));
                    order.setOrderNumber(rs.getString("order_number"));
                    order.setTotalAmount(rs.getInt("total_amount"));
                    order.setOrderedAt(rs.getTimestamp("ordered_at").toLocalDateTime());
                    orders.add(order);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return orders;
    }

    private Order recordToOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getLong("order_id"));
        order.setUserId(rs.getString("user_id"));
        order.setOrderedAt(rs.getTimestamp("ordered_at").toLocalDateTime());
        order.setOrderStatus(OrderStatus.valueOf(rs.getString("order_status")));
        order.setOrderNumber(rs.getString("order_number"));
        order.setTotalAmount(rs.getInt("total_amount"));
        order.setSavedPoint(rs.getInt("saved_point"));
        return order;
    }
}
