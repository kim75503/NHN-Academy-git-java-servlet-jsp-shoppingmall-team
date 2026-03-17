<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="container-fluid py-4">
    <h3 class="fw-bold mb-4">전체 주문 관리</h3>

    <div class="card mb-4 border-0 shadow-sm">
        <div class="card-body">
            <ul class="nav nav-pills">
                <li class="nav-item">
                    <a class="nav-link ${currentStatus eq 'ALL' ? 'active' : ''}" href="?status=ALL">전체</a>
                </li>
                <c:forEach var="status" items="${orderStatuses}">
                    <li class="nav-item">
                        <a class="nav-link ${currentStatus eq status.name() ? 'active' : ''}"
                           href="?status=${status.name()}">${status.description}</a>
                    </li>
                </c:forEach>
            </ul>
        </div>
    </div>

    <div class="card border-0 shadow-sm">
        <div class="table-responsive">
            <table class="table table-hover align-middle mb-0">
                <thead class="table-light">
                <tr>
                    <th>주문번호</th>
                    <th>주문자 ID</th>
                    <th>주문일시</th>
                    <th>결제금액</th>
                    <th>현재상태</th>
                    <th>상태변경</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="order" items="${orderPage.content}">
                    <tr>
                        <td class="fw-bold">${order.orderNumber}</td>
                        <td>${order.userId}</td>
                        <td>${order.orderedAt}</td>
                        <td><fmt:formatNumber value="${order.totalAmount}" pattern="#,###"/>원</td>
                        <td>
                            <span class="badge bg-secondary">${order.orderStatus.description}</span>
                        </td>
                        <td>
                            <form action="/admin/order/update-status.do" method="post" class="d-flex gap-2">
                                <input type="hidden" name="orderId" value="${order.orderId}">
                                <select name="newStatus" class="form-select form-select-sm" style="width: 130px;">
                                    <c:forEach var="status" items="${orderStatuses}">
                                        <option value="${status.name()}" ${order.orderStatus eq status ? 'selected' : ''}>
                                                ${status.description}
                                        </option>
                                    </c:forEach>
                                </select>
                                <button type="submit" class="btn btn-primary btn-sm">수정</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>