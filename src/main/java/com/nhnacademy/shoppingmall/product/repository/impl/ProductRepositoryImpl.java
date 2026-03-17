package com.nhnacademy.shoppingmall.product.repository.impl;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.exception.ProductNotFoundException;
import com.nhnacademy.shoppingmall.product.repository.ProductRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductRepositoryImpl implements ProductRepository {

    @Override
    public int save(Product product) {
        String sql = "insert into Products(product_name, product_price, product_stock, thumb_image, detail_image) values (?, ?, ?, ?, ?)";
        Connection connection = DbConnectionThreadLocal.getConnection();

        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getProductPrice());
            ps.setInt(3, product.getProductStock());
            ps.setString(4, product.getThumbImage());
            ps.setString(5, product.getDetailImage());

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int update(Product product) {
        String sql = "update Products set product_name = ?, product_price = ?, product_stock = ?, thumb_image = ?, detail_image = ? where product_id = ?";
        Connection connection = DbConnectionThreadLocal.getConnection();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getProductPrice());
            ps.setInt(3, product.getProductStock());
            ps.setString(4, product.getThumbImage());
            ps.setString(5, product.getDetailImage());
            ps.setInt(6, product.getProductId());

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteById(int productId) {
        String sql = "delete from Products where product_id = ?";
        Connection connection = DbConnectionThreadLocal.getConnection();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Product> findById(int productId) {
        String sql = "select product_id, product_name, product_price, product_stock, thumb_image, detail_image from Products where product_id = ?";
        Connection connection = DbConnectionThreadLocal.getConnection();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("thumb_image"),
                            rs.getString("detail_image")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    @Override
    public List<Product> findAll(int offset, int size) {
        String sql = "select product_id, product_name, product_price, product_stock, thumb_image, detail_image " +
                "from Products order by product_id desc limit ?, ?";
        Connection connection = DbConnectionThreadLocal.getConnection();

        List<Product> products = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, offset);
            ps.setInt(2, size);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("thumb_image"),
                            rs.getString("detail_image")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return products;
    }

    @Override
    public long totalCount() {
        String sql = "select count(*) as cnt from Products";
        Connection connection = DbConnectionThreadLocal.getConnection();

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getLong("cnt");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return 0;
    }

    @Override
    public int saveAndGetId(Product product) {
        String sql = "insert into Products(product_name, product_price, product_stock, thumb_image, detail_image) values (?, ?, ?, ?, ?)";
        Connection connection = DbConnectionThreadLocal.getConnection();

        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getProductPrice());
            ps.setInt(3, product.getProductStock());
            ps.setString(4, product.getThumbImage());
            ps.setString(5, product.getDetailImage());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        throw new RuntimeException("product id 생성 실패");
    }

    @Override
    public void updateProductStock(int productId, int stock) {
        String sql = "update Products set product_stock = ? where product_id = ?";
        Connection conn = DbConnectionThreadLocal.getConnection();

        try(PreparedStatement psmt = conn.prepareStatement(sql)) {
            psmt.setInt(1, stock);
            psmt.setInt(2, productId);

            int result = psmt.executeUpdate();

            if(result == 0) {
                throw new ProductNotFoundException(productId);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> getProductsByIds(List<Integer> productIds) {
        if (productIds == null || productIds.isEmpty()) {
            return Collections.emptyList();
        }

        String placeholders = productIds.stream()
                .map(id -> "?")
                .collect(Collectors.joining(","));

        String sql = "select * from Products where product_id in (" + placeholders + ")";

        List<Product> products = new ArrayList<>();
        Connection connection = DbConnectionThreadLocal.getConnection();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (int i = 0; i < productIds.size(); i++) {
                ps.setInt(i + 1, productIds.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("thumb_image"),
                            rs.getString("detail_image")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("상품 목록 조회 중 오류 발생: " + e.getMessage(), e);
        }

        return products;
    }
}