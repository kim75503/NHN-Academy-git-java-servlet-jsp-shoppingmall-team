<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>오류 발생</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
</head>
<body>
<div class="container py-5 text-center" style="min-height: 500px;">
    <div class="mb-4">
        <i class="bi bi-exclamation-octagon text-danger" style="font-size: 5rem;"></i>
    </div>

    <h2 class="fw-bold mb-3">죄송합니다. 요청을 처리할 수 없습니다.</h2>
    <p class="text-muted mb-5">시스템 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.</p>

    <div class="card border-0 bg-light p-4 d-inline-block text-start mb-5" style="max-width: 600px;">
        <h6 class="fw-bold text-danger"><i class="bi bi-bug me-2"></i>Error Message:</h6>
        <code class="text-dark">${not empty errorMessage ? errorMessage : "알 수 없는 오류가 발생했습니다."}</code>
    </div>

    <div class="d-flex justify-content-center gap-2">
        <a href="javascript:history.back()" class="btn btn-outline-secondary px-4">이전으로</a>
        <a href="${pageContext.request.contextPath}/index.do" class="btn btn-primary px-4">홈으로 이동</a>
    </div>
</div>
</body>
</html>