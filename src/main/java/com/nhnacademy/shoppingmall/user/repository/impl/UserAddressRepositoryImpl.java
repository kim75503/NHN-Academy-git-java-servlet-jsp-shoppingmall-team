package com.nhnacademy.shoppingmall.user.repository.impl;


import com.nhnacademy.shoppingmall.user.domain.UserAddress;
import com.nhnacademy.shoppingmall.user.repository.UserAddressRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserAddressRepositoryImpl implements UserAddressRepository {
    private final DataSource dataSource;

    @Override
    public int save(UserAddress userAddress) {
        String sql = "insert into User_Addresses (user_id, address_detail) values (?, ?)";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, userAddress.getUserId());
            ps.setString(2, userAddress.getAddressDetail());
            
            int result = ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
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
    public int update(UserAddress userAddress) {
        String sql = "update User_Addresses set address_detail = ? where address_id = ?";

        Connection conn = DataSourceUtils.getConnection(dataSource);
        try(PreparedStatement ps = conn.prepareStatement(sql)) {


            ps.setString(1, userAddress.getAddressDetail());
            ps.setLong(2, userAddress.getAddressId());

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public int deleteByAddressId(Long addressId) {
        String sql = "delete from User_Addresses where address_id = ?";

        Connection conn = DataSourceUtils.getConnection(dataSource);
        try(PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, addressId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public List<UserAddress> findAllByUserId(String userId) {
        String sql = "select address_id, user_id, address_detail from User_Addresses where user_id = ?";
        List<UserAddress> addressList = new ArrayList<>();

        Connection conn = DataSourceUtils.getConnection(dataSource);
        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    addressList.add(new UserAddress(
                            rs.getLong("address_id"),
                            rs.getString("user_id"),
                            rs.getString("address_detail")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return addressList;
    }

    @Override
    public Optional<UserAddress> findById(Long addressId) {
        String sql = "SELECT address_id, user_id, address_detail FROM User_Addresses WHERE address_id = ?";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, addressId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    UserAddress userAddress = new UserAddress(
                            rs.getLong("address_id"),
                            rs.getString("user_id"),
                            rs.getString("address_detail")
                    );
                    return Optional.of(userAddress);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return Optional.empty();
    }
}