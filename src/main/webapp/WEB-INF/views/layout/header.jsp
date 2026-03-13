<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!doctype html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    <title>NHN Academy Shopping Mall</title>
</head>
<body>
<header class="p-3 bg-dark text-white">
    <div class="container">
        <div class="d-flex flex-wrap align-items-center justify-content-center justify-content-lg-start">
            <a href="/" class="d-flex align-items-center mb-2 mb-lg-0 text-white text-decoration-none">
                <i class="bi bi-shop fs-2 me-2"></i> </a>

            <ul class="nav col-12 col-lg-auto me-lg-auto mb-2 justify-content-center mb-md-0">
                <li><a href="/index.do" class="nav-link px-2 text-secondary">Home</a></li>
                <c:choose>
                    <c:when test="${not empty sessionScope.user and sessionScope.user.userAuth == 'ROLE_ADMIN'}">
                        <li><a href="/admin/index.do" class="nav-link px-2 text-white fw-bold text-warning">관리자페이지</a></li>
                    </c:when>
                    <c:otherwise>
                        <li><a href="/mypage.do" class="nav-link px-2 text-white">마이페이지</a></li>
                    </c:otherwise>
                </c:choose>
            </ul>

            <form class="col-12 col-lg-auto mb-3 mb-lg-0 me-lg-3"
                  method="get"
                  action="${pageContext.request.contextPath}/product/list.do">
                <input type="search"
                       name="keyword"
                       class="form-control form-control-dark"
                       placeholder="상품명 검색"
                       aria-label="Search"
                       value="${param.keyword}">
            </form>

            <div class="text-end d-flex align-items-center justify-content-end">
                <a href="/cart/view.do" class="btn btn-outline-light me-3 position-relative">
                    <i class="bi bi-cart3"></i>
                    <c:if test="${not empty sessionScope.cart}">
                        <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                                ${sessionScope.cart.size}
                        </span>
                    </c:if>
                </a>

                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <span class="me-3">
                            <strong class="text-warning">${sessionScope.user.userName}님</strong>
                            <span class="badge bg-secondary ms-1">
                                <fmt:formatNumber value="${sessionScope.user.userPoint}" pattern="#,###" /> P
                            </span>
                        </span>
                        <form action="/logoutAction.do" method="post" class="d-inline">
                            <button type="submit" class="btn btn-outline-light btn-sm">로그아웃</button>
                        </form>
                    </c:when>
                    <c:otherwise>
                        <a class="btn btn-outline-light btn-sm me-2" href="/login.do">로그인</a>
                        <a class="btn btn-warning btn-sm" href="/signup.do">회원가입</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</header>