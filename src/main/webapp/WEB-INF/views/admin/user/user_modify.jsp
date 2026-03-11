<%-- /WEB-INF/views/admin/user_modify.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h3 class="fw-bold"><i class="bi bi-person-badge me-2"></i>회원 정보 수정</h3>
</div>

<div class="card border-0 shadow-sm">
    <div class="card-body p-4">
        <form action="/admin/user/update.do" method="post">
            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label fw-bold">아이디</label>
                    <input type="text" name="user_id" class="form-control bg-light" value="${targetUser.userId}" readonly>
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label fw-bold">이름</label>
                    <input type="text" name="user_name" class="form-control" value="${targetUser.userName}" required>
                </div>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label fw-bold">생년월일</label>
                    <input type="text" name="user_birth" class="form-control" value="${targetUser.userBirth}" placeholder="YYYYMMDD" required>
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label fw-bold">보유 포인트</label>
                    <input type="number" name="user_point" class="form-control" value="${targetUser.userPoint}" required>
                </div>
            </div>

            <div class="mb-4">
                <label class="form-label fw-bold">사용자 권한</label>
                <select name="user_auth" class="form-select">
                    <option value="ROLE_USER" ${targetUser.userAuth == 'ROLE_USER' ? 'selected' : ''}>일반 사용자 (ROLE_USER)</option>
                    <option value="ROLE_ADMIN" ${targetUser.userAuth == 'ROLE_ADMIN' ? 'selected' : ''}>관리자 (ROLE_ADMIN)</option>
                </select>
            </div>

            <div class="border-top pt-4 text-end">
                <a href="/admin/user/list.do" class="btn btn-outline-secondary me-2">취소</a>
                <button type="submit" class="btn btn-primary px-4">저장하기</button>
            </div>
        </form>
    </div>
</div>