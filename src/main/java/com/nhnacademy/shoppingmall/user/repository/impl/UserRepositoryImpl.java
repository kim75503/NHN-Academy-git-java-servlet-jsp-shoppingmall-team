package com.nhnacademy.shoppingmall.user.repository.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.domain.User.Auth;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {
    private final DataSource dataSource;

    @Override
    public Optional<User> findByUserIdAndUserPassword(String userId, String userPassword) {
        /*todo#3-1 회원의 아이디와 비밀번호를 이용해서 조회하는 코드 입니다.(로그인)
          해당 코드는 SQL Injection이 발생합니다. SQL Injection이 발생하지 않도록 수정하세요.
         */
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql ="select user_id, user_name, user_password, user_birth, user_auth, user_point, created_at, latest_login_at from Users where user_id= ? and user_password = ?" ;
        log.debug("sql:{}",sql);


        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, userId);
            ps.setString(2, userPassword);

            try(ResultSet rs =  ps.executeQuery()) {
                if(rs.next()){
                    User user = new User(
                            rs.getString("user_id"),
                            rs.getString("user_name"),
                            rs.getString("user_password"),
                            rs.getString("user_birth"),
                            User.Auth.valueOf(rs.getString("user_auth")),
                            rs.getInt("user_point"),
                            Objects.nonNull(rs.getTimestamp("created_at")) ? rs.getTimestamp("created_at").toLocalDateTime() : null,
                            Objects.nonNull(rs.getTimestamp("latest_login_at")) ? rs.getTimestamp("latest_login_at").toLocalDateTime() : null
                    );
                    return Optional.of(user);
                }
        }catch (SQLException e){
                throw new RuntimeException(e);}
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return Optional.empty();
    }

    @Override
    public Optional<User> findById(String userId) {
        //todo#3-2 회원조회
        String sql = "select * from Users where user_id=?";
        log.debug("findById:{}", sql);
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try(PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,userId);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return Optional.of(new User(
                            rs.getString("user_id"),
                            rs.getString("user_name"),
                            rs.getString("user_password"),
                            rs.getString("user_birth"),
                            User.Auth.valueOf(rs.getString("user_auth")),
                            rs.getInt("user_point"),
                            Objects.nonNull(rs.getTimestamp("created_at")) ? rs.getTimestamp("created_at").toLocalDateTime() : null,
                            Objects.nonNull(rs.getTimestamp("latest_login_at")) ? rs.getTimestamp("latest_login_at").toLocalDateTime() : null
                    ));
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
    public int save(User user) {
        //todo#3-3 회원등록, executeUpdate()을 반환합니다.
        String sql = "insert into Users(user_id, user_name, user_password, user_birth, user_auth, user_point, created_at, latest_login_at) values (?,?,?,?,?,?,?,?)";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, user.getUserId());
            ps.setString(2, user.getUserName());
            ps.setString(3, user.getUserPassword());
            ps.setString(4, user.getUserBirth());
            ps.setString(5, user.getUserAuth().name());
            ps.setInt(6, user.getUserPoint());
            ps.setTimestamp(7, Timestamp.valueOf(user.getCreatedAt()));
            if(user.getLatestLoginAt() != null){
                ps.setTimestamp(8, Timestamp.valueOf(user.getLatestLoginAt()));
            }else{
                ps.setTimestamp(8, null);
            }

            int result = ps.executeUpdate();
            log.debug("save-result:{}", result);
            return result;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public int deleteByUserId(String userId) {
        //todo#3-4 회원삭제, executeUpdate()을 반환합니다.
        String sql = "DELETE FROM Users WHERE user_id = ?";
        Connection conn = DataSourceUtils.getConnection(dataSource);
        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, userId);

            int result = ps.executeUpdate();
            log.debug("result:{}", result);
            return result;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }

    }

    @Override
    public int update(User user) {
        //todo#3-5 회원수정, executeUpdate()을 반환합니다.
        String sql = "UPDATE Users SET user_name = ?, user_password = ?, user_birth = ?, user_auth = ?, user_point = ? WHERE user_id = ?";
        Connection conn = DataSourceUtils.getConnection(dataSource);
        try (PreparedStatement ps = conn.prepareStatement(sql)) {


            ps.setString(1, user.getUserName());
            ps.setString(2, user.getUserPassword());
            ps.setString(3, user.getUserBirth());
            ps.setString(4, user.getUserAuth().name());
            ps.setInt(5, user.getUserPoint());
          /*  ps.setTimestamp(6, Timestamp.valueOf(user.getCreatedAt()));
            ps.setTimestamp(7, Timestamp.valueOf(user.getLatestLoginAt()));*/
            ps.setString(6,user.getUserId());

            return ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public int updateLatestLoginAtByUserId(String userId, LocalDateTime latestLoginAt) {
        //todo#3-6, 마지막 로그인 시간 업데이트, executeUpdate()을 반환합니다.
        String sql ="update Users set latest_login_at = ? where user_id = ?";
        Connection conn = DataSourceUtils.getConnection(dataSource);
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setTimestamp(1, Timestamp.valueOf(latestLoginAt));
            ps.setString(2, userId);
            return ps.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public int countByUserId(String userId) {
        //todo#3-7 userId와 일치하는 회원의 count를 반환합니다.
        String sql = "select count(*) as cnt from Users where user_id = ? ";
        Connection conn = DataSourceUtils.getConnection(dataSource);
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, userId);
            try(ResultSet rs = ps.executeQuery()){
                rs.next();
                return rs.getInt("cnt");
            }
        }catch (SQLException e ){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public int updatePoint(String userId, int amount) {
        String sql = "update Users set user_point = user_point + ? where user_id = ?";

        Connection conn = DataSourceUtils.getConnection(dataSource);

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, amount);
            ps.setString(2, userId);

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public Page<User> findAll(Auth auth, String userId, int page, int pageSize) {
        String sql = "select user_id, user_name, user_password, user_birth, user_auth, user_point, created_at, latest_login_at "
                + "from Users where 1=1";
        if (auth != null) {
            sql += " and user_auth = ?";
        }
        if (userId != null && !userId.isEmpty()) {
            sql += " and user_id like ?";
        }
        sql += " order by created_at desc limit ? offset ?";

        String countSql = "select count(*) from Users where 1=1";
        if (auth != null) {
            countSql += " and user_auth = ?";
        }
        if (userId != null && !userId.isEmpty()) {
            countSql += " and user_id like ?";
        }

        int offset = (page - 1) * pageSize;
        Connection conn = DataSourceUtils.getConnection(dataSource);
        List<User> userList = new ArrayList<>();
        long totalCount = 0;

        try {
            try (PreparedStatement psmt = conn.prepareStatement(sql)) {
                int idx = 1;
                if (auth != null) {
                    psmt.setString(idx++, auth.name());
                }
                if (userId != null && !userId.isEmpty()) {
                    psmt.setString(idx++, "%" + userId + "%");
                }
                psmt.setInt(idx++, pageSize);
                psmt.setInt(idx, offset);

                try (ResultSet rs = psmt.executeQuery()) {
                    while (rs.next()) {
                        userList.add(new User(
                                rs.getString("user_id"),
                                rs.getString("user_name"),
                                rs.getString("user_password"),
                                rs.getString("user_birth"),
                                User.Auth.valueOf(rs.getString("user_auth")),
                                rs.getInt("user_point"),
                                rs.getTimestamp("created_at").toLocalDateTime(),
                                rs.getTimestamp("latest_login_at") != null ? rs.getTimestamp("latest_login_at").toLocalDateTime() : null
                        ));
                    }
                }
            }

            try (PreparedStatement psmt = conn.prepareStatement(countSql)) {
                int idx = 1;
                if (auth != null) {
                    psmt.setString(idx++, auth.name());
                }
                if (userId != null && !userId.isEmpty()) {
                    psmt.setString(idx, "%" + userId + "%");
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

        return new Page<>(userList, totalCount);
    }

    @Override
    public int countByAllUser() {
        String sql = "select count(*) from Users";
        Connection conn = DataSourceUtils.getConnection(dataSource);

        int totalCount = 0;
        try(PreparedStatement psmt = conn.prepareStatement(sql);
            ResultSet rs = psmt.executeQuery()) {

            if (rs.next()) {
                totalCount = rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return totalCount;
    }
}
