package com.nhnacademy.shoppingmall.product.repository.impl;

import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.exception.ProductNotFoundException;
import com.nhnacademy.shoppingmall.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {

    private final DataSource datasource;

    @Override
    public int save(Product product) {
        String sql = "insert into Products(product_name, product_price, product_stock, thumb_image, thumb_image_type, detail_image, detail_image_type) values (?, ?, ?, ?, ?, ?, ?)";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getProductPrice());
            ps.setInt(3, product.getProductStock());
            ps.setString(4, product.getThumbImage());
            ps.setString(5,product.getThumbImageType());
            ps.setString(6, product.getDetailImage());
            ps.setString(7,product.getDetailImageType());

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }

    @Override
    public int update(Product product) {
        String sql = "update Products set product_name = ?, product_price = ?, product_stock = ?, thumb_image = ?, thumb_image_type = ?,detail_image = ?, detail_image_type = ? where product_id = ?";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getProductPrice());
            ps.setInt(3, product.getProductStock());
            ps.setString(4, product.getThumbImage());
            ps.setString(5, product.getThumbImageType());
            ps.setString(6, product.getDetailImage());
            ps.setString(7, product.getDetailImageType());
            ps.setInt(8, product.getProductId());

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }

    @Override
    public int deleteById(int productId) {
        String sql = "delete from Products where product_id = ?";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }

    @Override
    public Optional<Product> findById(int productId) {
        String sql = "select product_id, product_name, product_price, product_stock, thumb_image, thumb_image_type, detail_image, detail_image_type from Products where product_id = ?";
        Connection connection = DataSourceUtils.getConnection(datasource);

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
                            rs.getString("thumb_image_type"),
                            rs.getString("detail_image"),
                            rs.getString("detail_image_type")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return Optional.empty();
    }

    @Override
    public List<Product> findAll(int offset, int size) {
        String sql = "select product_id, product_name, product_price, product_stock, thumb_image, thumb_image_type, detail_image, detail_image_type " +
                "from Products order by product_id desc limit ?, ?";
        Connection connection = DataSourceUtils.getConnection(datasource);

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
                            rs.getString("thumb_image_type"),
                            rs.getString("detail_image"),
                            rs.getString("detail_image_type")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return products;
    }

    @Override
    public long totalCount() {
        String sql = "select count(*) as cnt from Products";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getLong("cnt");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return 0;
    }

    @Override
    public int saveAndGetId(Product product) {
        String sql = "insert into Products(product_name, product_price, product_stock, thumb_image, thumb_image_type, detail_image, detail_image_type) values (?, ?, ?, ?, ?, ?, ?)";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getProductPrice());
            ps.setInt(3, product.getProductStock());
            ps.setString(4, product.getThumbImage());
            ps.setString(5,product.getThumbImageType());
            ps.setString(6, product.getDetailImage());
            ps.setString(7,product.getDetailImageType());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        throw new RuntimeException("product id 생성 실패");
    }

    @Override
    public void updateProductStock(int productId, int stock) {
        String sql = "update Products set product_stock = ? where product_id = ?";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try(PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setInt(1, stock);
            psmt.setInt(2, productId);

            int result = psmt.executeUpdate();

            if(result == 0) {
                throw new ProductNotFoundException(productId);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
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
        Connection connection = DataSourceUtils.getConnection(datasource);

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
                            rs.getString("thumb_image_type"),
                            rs.getString("detail_image"),
                            rs.getString("detail_image_type")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("상품 목록 조회 중 오류 발생: " + e.getMessage(), e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return products;
    }

    @Override
    public List<Product> findAllByCategoryIds(List<Integer> categoryIds, int offset, int size) {
        String placeholders = String.join(",", Collections.nCopies(categoryIds.size(), "?"));

        String sql = "select distinct p.product_id, p.product_name, p.product_price, p.product_stock, p.thumb_image, p.thumb_image_type,p.detail_image, p.detail_image_type " +
                "from Products p " +
                "join Product_Category pc on p.product_id = pc.product_id " +
                "where pc.category_id in (" + placeholders + ") " +
                "order by p.product_id desc " +
                "limit ?, ?";

        Connection connection = DataSourceUtils.getConnection(datasource);
        List<Product> products = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int index = 1;

            for (Integer categoryId : categoryIds) {
                ps.setInt(index++, categoryId);
            }

            ps.setInt(index++, offset);
            ps.setInt(index, size);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("thumb_image"),
                            rs.getString("thumb_image_type"),
                            rs.getString("detail_image"),
                            rs.getString("detail_image_type")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return products;
    }

    @Override
    public long totalCountByCategoryIds(List<Integer> categoryIds) {
        String placeholders = String.join(",", Collections.nCopies(categoryIds.size(), "?"));

        String sql = "select count(distinct p.product_id) as cnt " +
                "from Products p " +
                "join Product_Category pc on p.product_id = pc.product_id " +
                "where pc.category_id in (" + placeholders + ")";

        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int index = 1;

            for (Integer categoryId : categoryIds) {
                ps.setInt(index++, categoryId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("cnt");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return 0;
    }

    @Override
    public List<Product> findAllByKeyword(String keyword, int offset, int size) {
        String sql = "select product_id, product_name, product_price, product_stock, thumb_image, thumb_image_type, detail_image, detail_image_type " +
                "from Products " +
                "where product_name like ? " +
                "order by product_id desc " +
                "limit ?, ?";

        Connection connection = DataSourceUtils.getConnection(datasource);
        List<Product> products = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setInt(2, offset);
            ps.setInt(3, size);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("thumb_image"),
                            rs.getString("thumb_image_type"),
                            rs.getString("detail_image"),
                            rs.getString("detail_image_type")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return products;
    }

    @Override
    public long totalCountByKeyword(String keyword) {
        String sql = "select count(*) as cnt " +
                "from Products " +
                "where product_name like ?";

        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("cnt");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return 0;
    }

    @Override
    public List<Product> findAllByCategoryIdsAndKeyword(List<Integer> categoryIds, String keyword, int offset, int size) {
        String placeholders = String.join(",", Collections.nCopies(categoryIds.size(), "?"));

        String sql = "select distinct p.product_id, p.product_name, p.product_price, p.product_stock, p.thumb_image,p.thumb_image_type, p.detail_image, p.detail_image_type " +
                "from Products p " +
                "join Product_Category pc on p.product_id = pc.product_id " +
                "where pc.category_id in (" + placeholders + ") " +
                "and p.product_name like ? " +
                "order by p.product_id desc " +
                "limit ?, ?";

        Connection connection = DataSourceUtils.getConnection(datasource);
        List<Product> products = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int index = 1;

            for (Integer categoryId : categoryIds) {
                ps.setInt(index++, categoryId);
            }

            ps.setString(index++, "%" + keyword + "%");
            ps.setInt(index++, offset);
            ps.setInt(index, size);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("thumb_image"),
                            rs.getString("thumb_image_type"),
                            rs.getString("detail_image"),
                            rs.getString("detail_image_type")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return products;
    }

    @Override
    public long totalCountByCategoryIdsAndKeyword(List<Integer> categoryIds, String keyword) {
        String placeholders = String.join(",", Collections.nCopies(categoryIds.size(), "?"));

        String sql = "select count(distinct p.product_id) as cnt " +
                "from Products p " +
                "join Product_Category pc on p.product_id = pc.product_id " +
                "where pc.category_id in (" + placeholders + ") " +
                "and p.product_name like ?";

        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int index = 1;

            for (Integer categoryId : categoryIds) {
                ps.setInt(index++, categoryId);
            }

            ps.setString(index, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("cnt");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return 0;
    }

    @Override
    public List<Product> findTopByCategoryId(int categoryId, int limit) {
        String sql = "select distinct p.product_id, p.product_name, p.product_price, p.product_stock, p.thumb_image,p.thumb_image_type, p.detail_image, p.detail_image_type " +
                "from Products p " +
                "join Product_Category pc on p.product_id = pc.product_id " +
                "where pc.category_id = ? " +
                "order by p.product_id desc " +
                "limit ?";

        Connection connection = DataSourceUtils.getConnection(datasource);
        List<Product> products = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ps.setInt(2, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("thumb_image"),
                            rs.getString("thumb_image_type"),
                            rs.getString("detail_image"),
                            rs.getString("detail_image_type")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return products;
    }
}