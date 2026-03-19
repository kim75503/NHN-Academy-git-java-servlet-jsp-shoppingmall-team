package com.nhnacademy.shoppingmall.point.repository.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PointHistoryRepositoryImpl implements PointHistoryRepository {
    private final DataSource dataSource;

    @Override
    public int save(PointHistory history) {
        String sql = "insert into Point_History (user_id, amount, description, created_at) values (?, ?, ?, ?)";

        Connection conn = DataSourceUtils.getConnection(dataSource);

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, history.getUserId());
            ps.setInt(2, history.getAmount());
            ps.setString(3, history.getDescription());
            ps.setTimestamp(4, Timestamp.valueOf(history.getCreatedAt()));

            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("포인트 이력 저장 중 오류 발생", e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    @Override
    public Page<PointHistory> findAllByUserId(String userId, int page, int pageSize) {
        Connection conn = DataSourceUtils.getConnection(dataSource);

        String sql = "select history_id, user_id, amount, description, created_at " +
                "from Point_History where user_id = ? order by created_at desc LIMIT ? offset ?";


        String countSql = "select COUNT(*) from Point_History where user_id = ?";

        List<PointHistory> content = new ArrayList<>();
        long totalCount = 0;
        int offset = (page - 1) * pageSize;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setInt(2, pageSize);
            ps.setInt(3, offset);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    content.add(PointHistory.builder()
                            .historyId(rs.getInt("history_id"))
                            .userId(rs.getString("user_id"))
                            .amount(rs.getInt("amount"))
                            .description(rs.getString("description"))
                            .createdAt(rs.getTimestamp("created_at").toLocalDateTime())
                            .build());
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("포인트 내역 조회 실패", e);
        }

        try (PreparedStatement ps = conn.prepareStatement(countSql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    totalCount = rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("포인트 내역 카운트 조회 실패", e);
        }finally {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
        
        return new Page<>(content, totalCount);
    }
}