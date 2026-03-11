<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>관리자 모드 - NHN Shopping Mall</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.5.0/font/bootstrap-icons.css">
    <style>
        body { background-color: #f8f9fa; }
        .sidebar { min-height: 100vh; background: #343a40; }
        .sidebar a { color: #adb5bd; text-decoration: none; }
        .sidebar a:hover, .sidebar a.active { color: #fff; background: #495057; }
    </style>
</head>
<body>
<div class="container-fluid">
    <div class="row">
        <nav class="col-md-2 d-none d-md-block sidebar p-3">
            <div class="mb-4 text-white text-center">
                <h4>Admin Panel</h4>
                <hr>
            </div>
            <div class="list-group list-group-flush">
                <c:set var="currentPath" value="${requestScope['jakarta.servlet.forward.servlet_path']}" />
                <a href="/admin/index.do" class="list-group-item list-group-item-action bg-transparent border-0 py-3 ${currentPath.contains('index') ? 'active' : ''}">
                    <i class="bi bi-speedometer2 me-2"></i> 대시보드
                </a>
                <a href="/admin/product/list.do" class="list-group-item list-group-item-action bg-transparent border-0 py-3 ${currentPath.contains('product') ? 'active' : ''}">
                    <i class="bi bi-box-seam me-2"></i> 상품 관리
                </a>
                <a href="/admin/user/list.do" class="list-group-item list-group-item-action bg-transparent border-0 py-3 ${currentPath.contains('user') ? 'active' : ''}">
                    <i class="bi bi-people me-2"></i> 회원 관리
                </a>
                <a href="/admin/product/list.do" class="list-group-item list-group-item-action bg-transparent border-0 py-3 ${currentPath.contains('product') ? 'active' : ''}">
                    <i class="bi bi-cart-check me-2"></i> 상품 관리
                </a>
                <a href="/admin/category/list.do" class="list-group-item list-group-item-action bg-transparent border-0 py-3 ${currentPath.contains('category') ? 'active' : ''}">
                    <i class="bi bi-cart-check me-2"></i> 카테고리 관리
                </a>
                <a href="/admin/order/list.do" class="list-group-item list-group-item-action bg-transparent border-0 py-3 ${currentPath.contains('order') ? 'active' : ''}">
                    <i class="bi bi-cart-check me-2"></i> 주문 관리
                </a>
                <hr class="text-secondary">
                <a href="/index.do" class="list-group-item list-group-item-action bg-transparent border-0 py-3">
                    <i class="bi bi-shop me-2"></i> 상단 쇼핑몰 가기
                </a>
            </div>
        </nav>

        <main class="col-md-10 ms-sm-auto px-md-4 py-4">
            <jsp:include page="${layout_content_holder}" />
        </main>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>