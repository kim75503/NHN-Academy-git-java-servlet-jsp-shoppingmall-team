package com.nhnacademy.shoppingmall.category.repository.impl;

import com.nhnacademy.shoppingmall.category.domain.Category;
import com.nhnacademy.shoppingmall.category.repository.CategoryRepository;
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
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CategoryRepositoryImpl implements CategoryRepository {

    private final DataSource dataSource;

    @Override
    public int save(Category category) {
        String sql = "insert into Categories(category_name, sort_order) values (?, ?)";
        Connection connection = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, category.getCategoryName());
            ps.setInt(2, category.getSortOrder());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }
    }

    @Override
    public int update(Category category) {
        String sql = "update Categories set category_name = ?, sort_order = ? where category_id = ?";
        Connection connection = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, category.getCategoryName());
            ps.setInt(2, category.getSortOrder());
            ps.setInt(3, category.getCategoryId());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }
    }

    @Override
    public int deleteById(int categoryId) {
        String sql = "delete from Categories where category_id = ?";
        Connection connection = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }
    }

    @Override
    public Optional<Category> findById(int categoryId) {
        String sql = "select category_id, category_name, sort_order from Categories where category_id = ?";
        Connection connection = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Category(
                            rs.getInt("category_id"),
                            rs.getString("category_name"),
                            rs.getInt("sort_order")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }

        return Optional.empty();
    }

    @Override
    public List<Category> findAllOrderBySortOrderAsc() {
        String sql = "select category_id, category_name, sort_order from Categories order by sort_order asc";
        Connection connection = DataSourceUtils.getConnection(dataSource);

        List<Category> categories = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                categories.add(new Category(
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getInt("sort_order")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }

        return categories;
    }

    @Override
    public List<Category> findAllOrderBySortOrderAsc(int offset, int size) {
        String sql = "select category_id, category_name, sort_order " +
                "from Categories " +
                "order by sort_order asc " +
                "limit ?, ?";
        Connection connection = DataSourceUtils.getConnection(dataSource);

        List<Category> categories = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, offset);
            ps.setInt(2, size);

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
            DataSourceUtils.releaseConnection(connection, dataSource);
        }

        return categories;
    }


    @Override
    public long totalCount() {
        String sql = "select count(*) as cnt from Categories";
        Connection connection = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getLong("cnt");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }

        return 0;
    }

    @Override
    public Category findTopPriorityCategoryByKeyword(String keyword) {
        String sql ="select category_id, category_name, sort_order " +
                    "from Categories " +
                    "where category_name like ? " +
                    "order by sort_order asc "+
                    "limit 1";

        Connection connection = DataSourceUtils.getConnection(dataSource);

        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1,"%" + keyword + "%");

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return new Category(
                            rs.getInt("category_id"),
                            rs.getString("category_name"),
                            rs.getInt("sort_order")
                    );
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }

        return null;
    }
}