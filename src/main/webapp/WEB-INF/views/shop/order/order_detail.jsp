<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3 class="fw-bold"><i class="bi bi-receipt me-2"></i>주문 상세 내역</h3>
        <a href="${pageContext.request.contextPath}/mypage/order-list.do" class="btn btn-outline-secondary btn-sm">목록으로 돌아가기</a>
    </div>

    <div class="row g-4">
        <%-- 1. 주문 정보 요약 --%>
        <div class="col-lg-4">
            <div class="card border-0 shadow-sm mb-4">
                <div class="card-body">
                    <h5 class="fw-bold mb-3">주문 정보</h5>
                    <div class="d-flex justify-content-between mb-2">
                        <span class="text-muted">주문번호</span>
                        <span class="fw-bold">${orderDetail.order.orderNumber}</span>
                    </div>
                    <div class="d-flex justify-content-between mb-2">
                        <span class="text-muted">주문일시</span>
                        <span><fmt:formatNumber value="" /><%-- 날짜 포맷팅 필요 시 추가 --%>${orderDetail.order.orderedAt}</span>
                    </div>
                    <div class="d-flex justify-content-between mb-2">
                        <span class="text-muted">상태</span>
                        <span class="badge ${orderDetail.order.orderStatus.name() == 'CANCELED' ? 'bg-danger' : 'bg-primary'}">
                            ${orderDetail.order.orderStatus.description}
                        </span>
                    </div>
                    <hr>
                    <div class="d-flex justify-content-between mb-0">
                        <span class="text-muted">총 결제금액</span>
                        <span class="fw-bold text-primary fs-5">
                            <fmt:formatNumber value="${orderDetail.order.totalAmount}" pattern="#,###"/>원
                        </span>
                    </div>
                </div>
            </div>

            <%-- [주문 취소 버튼] --%>
            <c:if test="${orderDetail.order.orderStatus.cancelable}">
                <form id="cancelForm" action="${pageContext.request.contextPath}/order/cancelAction.do" method="post">
                    <input type="hidden" name="orderId" value="${orderDetail.order.orderId}">
                    <button type="button" class="btn btn-danger w-100 py-3 fw-bold" onclick="confirmCancel()">
                        <i class="bi bi-x-circle me-2"></i>주문 취소하기
                    </button>
                </form>
                <p class="small text-muted mt-2 text-center">배송 준비 중 단계까지만 취소가 가능합니다.</p>
            </c:if>
        </div>

        <%-- 2. 상품 목록 --%>
        <div class="col-lg-8">
            <div class="card border-0 shadow-sm">
                <div class="card-body p-0">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light">
                        <tr>
                            <th class="ps-4">상품정보</th>
                            <th class="text-center">수량</th>
                            <th class="text-end pe-4">금액</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="item" items="${orderDetail.orderItems}">
                            <tr>
                                <td class="ps-4">
                                    <div class="d-flex align-items-center">
                                        <img src="/uploads/${item.thumbImage}" alt="${item.productName}"
                                             style="width: 60px; height: 60px; object-fit: cover;" class="rounded me-3">
                                        <span class="fw-bold">${item.productName}</span>
                                    </div>
                                </td>
                                <td class="text-center">${item.quantity}개</td>
                                <td class="text-end pe-4">
                                    <span class="d-block fw-bold"><fmt:formatNumber value="${item.subTotal}" pattern="#,###"/>원</span>
                                    <small class="text-muted">(단가: <fmt:formatNumber value="${item.unitPrice}" pattern="#,###"/>원)</small>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
    function confirmCancel() {
        if (confirm("정말로 이 주문을 취소하시겠습니까?\n취소 시 사용된 포인트와 재고가 복구됩니다.")) {
            document.getElementById('cancelForm').submit();
        }
    }
</script>