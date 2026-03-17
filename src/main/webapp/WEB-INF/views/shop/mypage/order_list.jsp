<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="container py-5" style="min-height: 700px;">
    <%-- 상단 헤더 --%>
    <div class="d-flex justify-content-between align-items-center mb-4 pb-2 border-bottom">
        <h3 class="fw-bold mb-0">
            <i class="bi bi-bag-check me-2"></i>내 주문 내역
        </h3>
        <a href="${pageContext.request.contextPath}/index.do" class="btn btn-outline-secondary btn-sm">
            쇼핑 계속하기
        </a>
    </div>

        <div class="mb-4">
            <ul class="nav nav-pills justify-content-center">
                <li class="nav-item">
                    <a class="nav-link ${empty currentStatus or currentStatus eq 'ALL' ? 'active' : ''}"
                       href="?status=ALL">전체</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentStatus eq 'COMPLETED_PAYMENT' ? 'active' : ''}"
                       href="?status=COMPLETED_PAYMENT">결제완료</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentStatus eq 'SHIPPING' ? 'active' : ''}"
                       href="?status=SHIPPING">배송중</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentStatus eq 'CANCELED' ? 'active' : ''}"
                       href="?status=CANCELED">취소내역</a>
                </li>
            </ul>
        </div>

    <div class="card border-0 shadow-sm">
        <div class="card-body p-0">
            <div class="table-responsive">
                <table class="table table-hover align-middle mb-0">
                    <thead class="table-light">
                    <tr>
                        <th class="ps-4" style="width: 20%;">주문번호</th>
                        <th style="width: 25%;">주문일자</th>
                        <th class="text-end" style="width: 20%;">결제금액</th>
                        <th class="text-center" style="width: 15%;">상태</th>
                        <th class="text-center pe-4" style="width: 20%;">상세보기</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:choose>
                        <%-- 주문 내역이 있는 경우 --%>
                        <c:when test="${not empty orderPage.content}">
                            <c:forEach var="order" items="${orderPage.content}">
                                <tr>
                                    <td class="ps-4">
                                        <span class="fw-bold text-primary">#${order.orderNumber}</span>
                                    </td>
                                    <td>
                                            <%-- LocalDateTime 포맷팅 --%>
                                        <fmt:parseDate value="${order.orderedAt}" pattern="yyyy-MM-dd'T'HH:mm" var="parsedDate" type="both" />
                                        <fmt:formatDate value="${parsedDate}" pattern="yyyy-MM-dd HH:mm" />
                                    </td>
                                    <td class="text-end fw-bold">
                                        <fmt:formatNumber value="${order.totalAmount}" pattern="#,###"/>원
                                    </td>
                                    <td class="text-center">
                                        <c:choose>
                                            <c:when test="${order.orderStatus == 'COMPLETED_PAYMENT'}">
                                                <span class="badge bg-success">주문 완료</span>
                                            </c:when>
                                            <c:when test="${order.orderStatus == 'WAITING_PAYMENT'}">
                                                <span class="badge bg-warning text-dark">결제 대기</span>
                                            </c:when>
                                            <c:when test="${order.orderStatus == 'CANCELED'}">
                                                <span class="badge bg-success">주문 취소</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-secondary">${order.orderStatus}</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="text-center pe-4">
                                        <a href="${pageContext.request.contextPath}/mypage/order-detail.do?orderId=${order.orderId}"
                                           class="btn btn-sm btn-outline-dark px-3">
                                            상세 정보
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>

                        <%-- 주문 내역이 없는 경우 --%>
                        <c:otherwise>
                            <tr>
                                <td colspan="5" class="text-center py-5">
                                    <i class="bi bi-box2 text-light display-1 d-block mb-3"></i>
                                    <p class="text-muted">아직 주문하신 내역이 없습니다.</p>
                                    <a href="/index.do" class="btn btn-primary btn-sm mt-2">첫 주문하러 가기</a>
                                </td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <%-- 페이징 처리 --%>
    <c:if test="${orderPage.totalCount > 1}">
        <nav class="mt-4">
            <ul class="pagination justify-content-center">
                    <%-- 이전 페이지 --%>
                <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                    <a class="page-link" href="?page=${currentPage - 1}">이전</a>
                </li>

                    <%-- 페이지 번호 --%>
                <c:forEach var="p" begin="1" end="${orderPage.totalCount}">
                    <li class="page-item ${p == currentPage ? 'active' : ''}">
                        <a class="page-link" href="?page=${p}">${p}</a>
                    </li>
                </c:forEach>

                    <%-- 다음 페이지 --%>
                <li class="page-item ${currentPage == orderPage.totalCount ? 'disabled' : ''}">
                    <a class="page-link" href="?page=${currentPage + 1}">다음</a>
                </li>
            </ul>
        </nav>
    </c:if>
</div>