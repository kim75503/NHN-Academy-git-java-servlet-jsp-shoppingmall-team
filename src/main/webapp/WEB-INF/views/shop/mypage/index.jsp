<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="mb-4">
    <h3 class="fw-bold">${sessionScope.user.userName}님, 반갑습니다!</h3>
    <p class="text-muted">회원님의 쇼핑 현황을 한눈에 확인하세요.</p>
</div>

<div class="row g-4">
    <div class="col-md-6">
        <div class="card h-100 border-0 shadow-sm bg-primary text-white">
            <div class="card-body p-4">
                <h6 class="text-white-50">사용 가능 포인트</h6>
                <h2 class="display-6 fw-bold mb-3">
                    <fmt:formatNumber value="${sessionScope.user.userPoint}" pattern="#,###" /> P
                </h2>
                <a href="/mypage/point-history.do" class="btn btn-light btn-sm">내역 보기</a>
            </div>
        </div>
    </div>

    <div class="col-md-6">
        <div class="card h-100 border-0 shadow-sm">
            <div class="card-body p-4">
                <h6 class="text-muted">내 계정 정보</h6>
                <ul class="list-unstyled mt-3">
                    <li><strong>아이디:</strong> ${sessionScope.user.userId}</li>
                    <li><strong>생년월일:</strong> ${sessionScope.user.userBirth}</li>
                    <li><strong>권한:</strong> ${sessionScope.user.userAuth}</li>
                </ul>
                <a href="/mypage/user-modify.do" class="btn btn-outline-primary btn-sm">정보 수정</a>
            </div>
        </div>
    </div>
</div>