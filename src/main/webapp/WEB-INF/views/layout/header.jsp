<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!doctype html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    <title>NHN Academy Shopping Mall</title>
</head>
<body>
<header class="p-3 bg-dark text-white">
    <div class="container">
        <div class="d-flex flex-wrap align-items-center justify-content-center justify-content-lg-start">
            <a href="/" class="d-flex align-items-center mb-2 mb-lg-0 text-white text-decoration-none">
                <svg class="bi me-2" width="40" height="32" role="img" aria-label="Bootstrap"><use xlink:href="#bootstrap"></use></svg>
            </a>

            <ul class="nav col-12 col-lg-auto me-lg-auto mb-2 justify-content-center mb-md-0">
                <li><a href="/index.do" class="nav-link px-2 text-secondary">Home</a></li>
                <c:choose>
                    <%-- 관리자 권한인 경우 --%>
                    <c:when test="${sessionScope.user.userAuth == 'ROLE_ADMIN'}">
                        <li><a href="/admin/index.do" class="nav-link px-2 text-white fw-bold text-warning">관리자페이지</a></li>
                    </c:when>
                    <%-- 일반 사용자인 경우 --%>
                    <c:otherwise>
                        <li><a href="/mypage.do" class="nav-link px-2 text-white">마이페이지</a></li>
                    </c:otherwise>
                </c:choose>
            </ul>

            <form class="col-12 col-lg-auto mb-3 mb-lg-0 me-lg-3">
                <input type="search" class="form-control form-control-dark" placeholder="Search..." aria-label="Search">
            </form>

            <div class="text-end">
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                            <span class="me-3">
                                <strong class="text-warning">${sessionScope.user.userName}님</strong>
                                <span class="badge bg-secondary ms-1">
                                    <fmt:formatNumber value="${sessionScope.user.userPoint}" pattern="#,###" /> P
                                </span>
                            </span>
                        <form action="/logoutAction.do" method="post" class="d-inline">
                            <button type="submit" class="btn btn-outline-light me-2">로그아웃</button>
                        </form>
                    </c:when>
                    <c:otherwise>
                        <a class="btn btn-outline-light me-2" href="/login.do">로그인</a>
                        <a class="btn btn-warning" href="/signup.do">회원가입</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</header>