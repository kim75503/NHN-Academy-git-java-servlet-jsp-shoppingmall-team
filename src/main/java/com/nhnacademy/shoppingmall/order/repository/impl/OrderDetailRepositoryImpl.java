package com.nhnacademy.shoppingmall.order.repository.impl;

import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.repository.OrderDetailRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OrderDetailRepositoryImpl implements OrderDetailRepository {
    private final DataSource dataSource;
    @Override
    public int save(OrderDetail orderDetail) {
        String sql = "insert into Order_Details (order_id, product_id, quantity, unit_price) values (?, ?, ?, ?)";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement psmt = conn.prepareStatement(sql)) {
            psmt.setLong(1, orderDetail.getOrderId());
            psmt.setInt(2, orderDetail.getProductId());
            psmt.setInt(3, orderDetail.getQuantity());
            psmt.setInt(4, orderDetail.getUnitPrice());

            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public List<OrderDetail> findAllByOrderId(Long orderId) {
        String sql = "select * from Order_Details where order_id = ?";
        Connection conn = DataSourceUtils.getConnection(dataSource);
        List<OrderDetail> orderDetails = new ArrayList<>();

        try (PreparedStatement psmt = conn.prepareStatement(sql)) {
            psmt.setLong(1, orderId);

            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    orderDetails.add(recordToOrderDetail(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return orderDetails;
    }

    private OrderDetail recordToOrderDetail(ResultSet rs) throws SQLException {
        OrderDetail detail = new OrderDetail();
        detail.setDetailId(rs.getLong("detail_id"));
        detail.setOrderId(rs.getLong("order_id"));
        detail.setProductId(rs.getInt("product_id"));
        detail.setQuantity(rs.getInt("quantity"));
        detail.setUnitPrice(rs.getInt("unit_price"));
        return detail;
    }
}