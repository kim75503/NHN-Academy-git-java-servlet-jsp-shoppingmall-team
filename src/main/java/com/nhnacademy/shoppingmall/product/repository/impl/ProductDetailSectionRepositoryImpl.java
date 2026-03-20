package com.nhnacademy.shoppingmall.product.repository.impl;

import com.nhnacademy.shoppingmall.product.domain.ProductDetailSection;
import com.nhnacademy.shoppingmall.product.repository.ProductDetailSectionRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


@Repository
@RequiredArgsConstructor
public class ProductDetailSectionRepositoryImpl implements ProductDetailSectionRepository {

    private final DataSource datasource;

    @Override
    public int save(ProductDetailSection productDetailSection) {
        String sql = "insert into Product_Detail_Section " +
                "(product_id, section_order, section_name, description, image, image_type ) "+
                "value (?, ?, ?, ?, ?, ?)";

        Connection connection = DataSourceUtils.getConnection(datasource);

        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, productDetailSection.getProductId());
            ps.setInt(2, productDetailSection.getSectionOrder());
            ps.setString(3, productDetailSection.getSectionName());
            ps.setString(4, productDetailSection.getDescription());
            ps.setString(5, productDetailSection.getDescriptionImage());
            ps.setString(6, productDetailSection.getDescriptionImageType());
            return ps.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductDetailSection> findByProductId(int productId) {
        String sql = "select detail_id, product_id, section_order, section_name, description, image, image_type " +
                "from Product_Detail_Section " +
                "where product_id = ? " +
                "order by section_order asc";

        Connection connection = DataSourceUtils.getConnection(datasource);
        List<ProductDetailSection> sections = new ArrayList<>();

        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, productId);

            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    sections.add(new ProductDetailSection(
                            rs.getInt("detail_id"),
                            rs.getInt("product_id"),
                            rs.getInt("section_order"),
                            rs.getString("section_name"),
                            rs.getString("description"),
                            rs.getString("image"),
                            rs.getString("image_type")


                    ));
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return sections;
    }

    @Override
    public int deleteByProductId(int productId) {
        String sql = "delete from Product_Detail_Section where product_id = ?";

        Connection connection = DataSourceUtils.getConnection(datasource);

        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, productId);
            return ps.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
