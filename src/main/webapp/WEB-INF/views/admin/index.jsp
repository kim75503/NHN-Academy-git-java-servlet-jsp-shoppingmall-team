<%-- /WEB-INF/views/admin/index.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
    <h1 class="h2">관리자 대시보드</h1>
    <div class="text-muted">기준 일시: <fmt:formatDate value="<%= new java.util.Date() %>" pattern="yyyy-MM-dd HH:mm" /></div>
</div>

<div class="row g-4">
    <div class="col-md-3">
        <div class="card text-white bg-primary shadow-sm border-0">
            <div class="card-body">
                <h5 class="card-title">오늘 주문건수</h5>
                <p class="card-text fs-2 fw-bold">${stats.todayOrderCount}건</p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-white bg-success shadow-sm border-0">
            <div class="card-body">
                <h5 class="card-title">오늘 매출액</h5>
                <p class="card-text fs-2 fw-bold">
                    <fmt:formatNumber value="${stats.todaySalesAmount}" pattern="#,###" />원
                </p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-white bg-info shadow-sm border-0">
            <div class="card-body">
                <h5 class="card-title">전체 회원수</h5>
                <p class="card-text fs-2 fw-bold">${stats.todayUserCount}명</p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-white bg-warning shadow-sm border-0">
            <div class="card-body">
                <h5 class="card-title">문의 답변대기</h5>
                <p class="card-text fs-2 fw-bold">${stats.pendingInquiryCount}건</p>
            </div>
        </div>
    </div>
</div>

<div class="mt-5">
    <div class="d-flex justify-content-between align-items-center">
        <h4>최근 주문 내역 요약</h4>
        <a href="/admin/order/list.do" class="btn btn-sm btn-outline-primary">전체보기</a>
    </div>
    <div class="table-responsive bg-white rounded shadow-sm p-3 mt-2">
        <table class="table table-hover align-middle">
            <thead class="table-light">
            <tr>
                <th>주문번호</th>
                <th>주문자</th>
                <th>결제금액</th>
                <th>주문시간</th>
                <th>상태</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="order" items="${recentOrders}">
                <tr>
                    <td class="fw-bold">${order.orderId}</td>
                    <td>${order.userId}</td>
                    <td><fmt:formatNumber value="${order.totalAmount}" pattern="#,###" />원</td>
                    <td>
                        <fmt:parseDate value="${order.orderedAt}" pattern="yyyy-MM-dd'T'HH:mm:ss" var="pDate" type="both" />
                        <fmt:formatDate value="${pDate}" pattern="MM-dd HH:mm" />
                    </td>
                    <td>
                        <c:choose>
                            <c:when test="${order.orderStatus == 'COMPLETED_PAYMENT'}">
                                <span class="badge bg-success">결제완료</span>
                            </c:when>
                            <c:when test="${order.orderStatus == 'SHIPPING'}">
                                <span class="badge bg-primary">배송중</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge bg-secondary">${order.orderStatus}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty recentOrders}">
                <tr>
                    <td colspan="5" class="text-center py-4 text-muted">최근 주문 내역이 없습니다.</td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>