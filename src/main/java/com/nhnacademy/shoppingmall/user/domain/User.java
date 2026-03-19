package com.nhnacademy.shoppingmall.user.domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.Objects;

public class User {

    public enum Auth {
        ROLE_ADMIN, ROLE_USER
    }

    @NotBlank(message = "사용자 ID는 필수입니다.")
    @Size(min = 2, max = 20, message = "사용자 ID는 2자 이상 20자 이하여야 합니다.")
    private String userId;

    @NotBlank(message = "사용자 이름은 필수입니다.")
    @Size(min = 2, max = 20, message = "사용자 이름은 2자 이상 20자 이하여야 합니다.")
    private String userName;

    @NotBlank(message = "비밀번호는 필수입니다.")
    @Size(min = 4, message = "비밀번호는 4자 이상이어야 합니다.")
    private String userPassword;

    @NotBlank(message = "생년월일은 필수입니다.")
    @Pattern(regexp = "\\d{8}", message = "생년월일은 8자리 숫자여야 합니다. (예: 19900101)")
    private String userBirth;

    @NotNull(message = "권한은 필수입니다.")
    private Auth userAuth;

    @Min(value = 0, message = "포인트는 0 이상이어야 합니다.")
    private int userPoint;

    private LocalDateTime createdAt;
    private LocalDateTime latestLoginAt;
    public boolean isFirstLoginToday;

    public User(String userId, String userName, String userPassword, String userBirth,
                Auth userAuth, int userPoint, LocalDateTime createdAt, LocalDateTime latestLoginAt) {
        this.userId = userId;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userBirth = userBirth;
        this.userAuth = userAuth;
        this.userPoint = userPoint;
        this.createdAt = createdAt;
        this.latestLoginAt = latestLoginAt;
    }

    public String getUserId() { return userId; }
    public String getUserName() { return userName; }
    public String getUserPassword() { return userPassword; }
    public String getUserBirth() { return userBirth; }
    public Auth getUserAuth() { return userAuth; }
    public int getUserPoint() { return userPoint; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getLatestLoginAt() { return latestLoginAt; }
    public boolean getFirstLoginToday() { return isFirstLoginToday; }

    public void setUserName(String userName) { this.userName = userName; }
    public void setUserPassword(String userPassword) { this.userPassword = userPassword; }
    public void setUserBirth(String userBirth) { this.userBirth = userBirth; }
    public void setUserAuth(Auth userAuth) { this.userAuth = userAuth; }
    public void setUserPoint(int userPoint) { this.userPoint = userPoint; }
    public void setFirstLoginToday(boolean flag) { this.isFirstLoginToday = flag; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return userPoint == user.userPoint &&
                Objects.equals(userId, user.userId) &&
                Objects.equals(userName, user.userName) &&
                Objects.equals(userPassword, user.userPassword) &&
                Objects.equals(userBirth, user.userBirth) &&
                userAuth == user.userAuth;
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, userName, userPassword, userBirth, userAuth, userPoint);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", userPassword='" + userPassword + '\'' +
                ", userBirth='" + userBirth + '\'' +
                ", userAuth=" + userAuth +
                ", userPoint=" + userPoint +
                ", createdAt=" + createdAt +
                ", latestLoginAt=" + latestLoginAt +
                '}';
    }
}