<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>

<div class="card border-0 shadow-sm">
    <div class="card-header bg-white py-3">
        <h5 class="mb-0 fw-bold">회원 정보 수정</h5>
    </div>
    <div class="card-body p-4">
        <form action="/mypage/user-modifyAction.do" method="post">
            <div class="mb-3">
                <label class="form-label text-muted">아이디</label>
                <input type="text" class="form-control bg-light" value="${user.userId}" readonly>
                <div class="form-text">아이디는 변경할 수 없습니다.</div>
            </div>

            <div class="mb-3">
                <label for="user_name" class="form-label">이름</label>
                <input type="text" class="form-control" id="user_name" name="user_name" value="${user.userName}" required>
            </div>

            <div class="mb-3">
                <label for="user_birth" class="form-label">생년월일</label>
                <input type="text" class="form-control" id="user_birth" name="user_birth" value="${user.userBirth}" placeholder="YYYYMMDD" required>
            </div>

            <div class="mb-4">
                <label for="user_password" class="form-label">새 비밀번호</label>
                <input type="password" class="form-control" id="user_password" name="user_password" placeholder="변경 시에만 입력하세요">
            </div>

            <div class="text-end border-top pt-3">
                <a href="/mypage/index.do" class="btn btn-link text-decoration-none text-muted me-2">취소</a>
                <button type="submit" class="btn btn-primary px-4">정보 수정 완료</button>
            </div>
        </form>
    </div>
</div>