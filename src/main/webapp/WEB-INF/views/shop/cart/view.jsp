<%-- /WEB-INF/views/shop/cart/view.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="container py-5" style="min-height: 600px;">
    <div class="d-flex justify-content-between align-items-center mb-4 pb-2 border-bottom">
        <h3 class="fw-bold mb-0">
            <i class="bi bi-cart3 me-2"></i>장바구니
        </h3>
        <c:if test="${not empty cartItems}">
            <a href="/cart/clear.do" class="btn btn-outline-secondary btn-sm" onclick="return confirm('장바구니를 모두 비우시겠습니까?')">
                <i class="bi bi-trash me-1"></i>전체 삭제
            </a>
        </c:if>
    </div>

    <c:choose>
        <%-- 장바구니에 상품이 있는 경우 --%>
        <c:when test="${not empty cartItems}">
            <div class="row g-4">
                <div class="col-lg-8">
                    <div class="card border-0 shadow-sm">
                        <div class="table-responsive">
                            <table class="table align-middle mb-0">
                                <thead class="table-light">
                                <tr>
                                    <th class="ps-4">상품 정보</th>
                                    <th class="text-center">가격</th>
                                    <th class="text-center" style="width: 150px;">수량</th>
                                    <th class="text-center">소계</th>
                                    <th class="text-center">삭제</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="item" items="${cartItems}">
                                    <tr>
                                        <td class="ps-4">
                                            <div class="fw-bold text-dark">${item.productName}</div>
                                            <small class="text-muted">상품 번호: #${item.productId}</small>
                                        </td>
                                        <td class="text-center">
                                            <fmt:formatNumber value="${item.price}" pattern="#,###"/>원
                                        </td>
                                        <td class="text-center">
                                            <div class="input-group input-group-sm justify-content-center">
                                                <a href="/cart/update.do?product_id=${item.productId}&action=decrease" class="btn btn-outline-secondary">-</a>
                                                <span class="input-group-text bg-white px-3">${item.quantity}</span>
                                                <a href="/cart/update.do?product_id=${item.productId}&action=increase" class="btn btn-outline-secondary">+</a>
                                            </div>
                                        </td>
                                        <td class="text-center fw-bold text-primary">
                                            <fmt:formatNumber value="${item.price * item.quantity}" pattern="#,###"/>원
                                        </td>
                                        <td class="text-center">
                                            <a href="/cart/delete.do?product_id=${item.productId}" class="text-danger fs-5">
                                                <i class="bi bi-x-circle"></i>
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>

                    <div class="mt-3">
                        <a href="/index.do" class="btn btn-link text-decoration-none p-0 text-secondary">
                            <i class="bi bi-arrow-left me-1"></i>쇼핑 계속하기
                        </a>
                    </div>
                </div>

                    <%-- 우측 결제 요약 영역 --%>
                <div class="col-lg-4">
                    <div class="card border-0 shadow-sm p-4 bg-light">
                        <h5 class="fw-bold mb-4">주문 요약</h5>
                        <div class="d-flex justify-content-between mb-3">
                            <span>상품 금액</span>
                            <span><fmt:formatNumber value="${totalPrice}" pattern="#,###"/>원</span>
                        </div>
                        <div class="d-flex justify-content-between mb-3 text-success">
                            <span>배송비</span>
                            <span>무료</span>
                        </div>
                        <hr>
                        <div class="d-flex justify-content-between mb-4">
                            <span class="fw-bold fs-5">총 결제 금액</span>
                            <span class="fw-bold fs-5 text-primary">
                                <fmt:formatNumber value="${totalPrice}" pattern="#,###"/>원
                            </span>
                        </div>
                        <form action="/order/form.do" method="get">
                            <button type="submit" class="btn btn-warning btn-lg w-100 fw-bold">주문하기</button>
                        </form>
                    </div>
                </div>
            </div>
        </c:when>

        <%-- 장바구니가 비어있는 경우 --%>
        <c:otherwise>
            <div class="text-center py-5">
                <i class="bi bi-cart-x display-1 text-light mb-4 d-block"></i>
                <h4 class="text-muted">장바구니에 담긴 상품이 없습니다.</h4>
                <p class="text-secondary mb-4">원하는 상품을 담아보세요!</p>
                <a href="/index.do" class="btn btn-primary px-5 py-2">쇼핑하러 가기</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>