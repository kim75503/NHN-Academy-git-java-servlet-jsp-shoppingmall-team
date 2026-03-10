<%@ page contentType="text/html;charset=UTF-8" language="java" trimDirectiveWhitespaces="true" session="false" %>

<div style="margin: auto; width: 400px;">
    <div class="p-2">
        <form method="post" action="/signupAction.do">

            <h1 class="h3 mb-3 fw-normal">Please sign up</h1>

            <%-- 아이디 --%>
            <div class="form-floating mb-2">
                <input type="text" name="user_id" class="form-control" id="user_id" placeholder="회원 아이디" required>
                <label for="user_id">회원아이디</label>
            </div>

            <%-- 이름 --%>
            <div class="form-floating mb-2">
                <input type="text" name="user_name" class="form-control" id="user_name" placeholder="이름" required>
                <label for="user_name">이름</label>
            </div>

            <%-- 비밀번호 --%>
            <div class="form-floating mb-2">
                <input type="password" name="user_password" class="form-control" id="user_password" placeholder="비밀번호" required>
                <label for="user_password">비밀번호</label>
            </div>

            <%-- 생년월일 --%>
            <div class="form-floating mb-2">
                <input type="text" name="user_birth" class="form-control" id="user_birth" placeholder="생년월일(8자리)" pattern="\d{8}" title="YYYYMMDD 형식으로 8자리를 입력해주세요" required>
                <label for="user_birth">생년월일 (예: 19950101)</label>
            </div>

            <button class="w-100 btn btn-lg btn-primary mt-3" type="submit">Sign up</button>

            <p class="mt-5 mb-3 text-muted">© 2022-2024</p>

        </form>
    </div>
</div>