package com.nhnacademy.shoppingmall.productcategory.repository.impl;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.productcategory.repository.ProductCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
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
public class ProductCategoryRepositoryImpl implements ProductCategoryRepository {


    private final DataSource datasource;


    @Override
    public int save(int productId, int categoryId) {
        String sql = "insert into Product_Category(product_id, category_id) values (?, ?)";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);
            ps.setInt(2, categoryId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }
    }

    @Override
    public int deleteByProductId(int productId) {
        String sql = "delete from Product_Category where product_id = ?";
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
    public List<Integer> findCategoryIdsByProductId(int productId) {
        String sql = "select category_id from Product_Category where product_id = ?";
        Connection connection = DataSourceUtils.getConnection(datasource);
        List<Integer> categoryIds = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    categoryIds.add(rs.getInt("category_id"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return categoryIds;
    }

    @Override
    public int countByProductId(int productId) {
        String sql = "select count(*) as cnt from Product_Category where product_id = ?";
        Connection connection = DataSourceUtils.getConnection(datasource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("cnt");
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
    public List<Category> findCategoriesByProductId(int productId) {
        String sql = "select c.category_id, c.category_name, c.sort_order " +
                "from Product_Category pc " +
                "join Categories c on pc.category_id = c.category_id " +
                "where pc.product_id = ? " +
                "order by c.sort_order asc";

        Connection connection = DataSourceUtils.getConnection(datasource);
        List<Category> categories = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    categories.add(new Category(
                            rs.getInt("category_id"),
                            rs.getString("category_name"),
                            rs.getInt("sort_order")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, datasource);
        }

        return categories;
    }
}