package com.nhnacademy.shoppingmall.cart.repository.impl;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.cart.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.apache.taglibs.standard.tag.common.sql.DataSourceUtil;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class CartRepositoryImpl implements CartRepository {

    private final DataSource datasource;

    @Override
    public void createCartIfNotExists(String userId) {
        String sql = "insert ignore into Cart (user_id) values (?)";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setString(1, userId);
            psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("장바구니 생성 중 오류 발생", e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }

    @Override
    public void upsert(String userId, int productId, int quantity) {
        String sql = "insert into CartItem (cart_id, product_id, quantity) " +
                "select cart_id, ?, ? from Cart where user_id = ? " +
                "on duplicate key update quantity = quantity + ?";

        Connection connection = DataSourceUtils.getConnection(datasource);

        try(PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setInt(1, productId);
            psmt.setInt(2, quantity);
            psmt.setString(3, userId);
            psmt.setInt(4, quantity);
            psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("장바구니 아이템 추가/업데이트 중 오류 발생", e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }

    @Override
    public List<CartItem> findAllByUserId(String userId) {
        String sql = "select p.product_id, p.product_name, p.product_price, ci.quantity " +
                "from CartItem ci " +
                "join Cart c on ci.cart_id = c.cart_id " +
                "join Products p on ci.product_id = p.product_id " +
                "where c.user_id = ?";

        Connection connection = DataSourceUtils.getConnection(datasource);
        List<CartItem> items = new ArrayList<>();

        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setString(1, userId);
            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    items.add(new CartItem(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("quantity")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("장바구니 내역 조회 중 오류 발생", e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
        return items;
    }

    @Override
    public void delete(String userId, int productId) {
        String sql = "delete ci from CartItem ci " +
                "join Cart c on ci.cart_id = c.cart_id " +
                "where c.user_id = ? and ci.product_id = ?";

        Connection connection = DataSourceUtils.getConnection(datasource);
        try(PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setString(1, userId);
            psmt.setInt(2, productId);
            psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("장바구니 아이템 삭제 중 오류 발생", e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }

    @Override
    public void deleteAll(String userId) {
        String sql = "delete ci from CartItem ci " +
                "join Cart c on ci.cart_id = c.cart_id " +
                "where c.user_id = ?";

        Connection connection = DataSourceUtils.getConnection(datasource);
        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setString(1, userId);
            psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("장바구니 전체 비우기 중 오류 발생", e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }

    @Override
    public void updateQuantity(String userId, int productId, int quantity) {
        String sql = "update CartItem ci " +
                "join Cart c on ci.cart_id = c.cart_id " +
                "set ci.quantity = ? " +
                "where c.user_id = ? and ci.product_id = ?";

        Connection connection = DataSourceUtils.getConnection(datasource);
        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setInt(1, quantity);
            psmt.setString(2, userId);
            psmt.setInt(3, productId);
            psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("장바구니 수량 변경 중 오류 발생", e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }
}