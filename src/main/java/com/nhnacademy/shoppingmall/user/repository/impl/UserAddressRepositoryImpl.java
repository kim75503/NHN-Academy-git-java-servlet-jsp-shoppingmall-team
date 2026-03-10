package com.nhnacademy.shoppingmall.user.repository.impl;


import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.user.domain.UserAddress;
import com.nhnacademy.shoppingmall.user.repository.UserAddressRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserAddressRepositoryImpl implements UserAddressRepository {

    @Override
    public int save(UserAddress userAddress) {
        String sql = "insert into User_Addresses (user_id, address_detail) values (?, ?)";
        Connection conn = DbConnectionThreadLocal.getConnection();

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
        }
    }

    @Override
    public int update(UserAddress userAddress) {
        String sql = "update User_Addresses set address_detail = ? where address_id = ?";

        Connection conn = DbConnectionThreadLocal.getConnection();
        try(PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, userAddress.getAddressDetail());
            ps.setLong(2, userAddress.getAddressId());

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteByAddressId(Long addressId) {
        String sql = "delete from User_Addresses where address_id = ?";

        Connection conn = DbConnectionThreadLocal.getConnection();
        try(PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, addressId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserAddress> findAllByUserId(String userId) {
        String sql = "select address_id, user_id, address_detail from User_Addresses where user_id = ?";
        List<UserAddress> addressList = new ArrayList<>();

        Connection conn = DbConnectionThreadLocal.getConnection();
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
        }
        return addressList;
    }

    @Override
    public Optional<UserAddress> findById(Long addressId) {
        String sql = "SELECT address_id, user_id, address_detail FROM User_Addresses WHERE address_id = ?";
        Connection conn = DbConnectionThreadLocal.getConnection();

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
        }
        return Optional.empty();
    }
}