<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="container py-5">
    <div class="mb-4">
        <h3 class="fw-bold"><i class="bi bi-credit-card me-2"></i>주문서 작성</h3>
        <p class="text-muted">주문 내용을 확인하신 후 결제를 진행해주세요.</p>
    </div>

    <form action="/orderAction.do" method="post" id="orderForm">
        <div class="row g-4">
            <div class="col-lg-8">

                <div class="card border-0 shadow-sm mb-4">
                    <div class="card-header bg-white py-3">
                        <h5 class="mb-0 fw-bold">배송지 선택</h5>
                    </div>
                    <div class="card-body p-4">
                        <div class="list-group">
                            <c:forEach var="addr" items="${userAddresses}" varStatus="status">
                                <label class="list-group-item d-flex gap-3 py-3">
                                    <input class="form-check-input flex-shrink-0" type="radio" name="addressId" value="${addr.addressId}" ${status.first ? 'checked' : ''}>
                                    <span class="pt-1 form-checked-content">
                                        <strong>배송지 #${addr.addressId}</strong>
                                        <small class="d-block text-muted">${addr.addressDetail}</small>
                                    </span>
                                </label>
                            </c:forEach>
                            <label class="list-group-item d-flex gap-3 py-3">
                                <input class="form-check-input flex-shrink-0" type="radio" name="addressId" value="new">
                                <span class="pt-1 form-checked-content">
                                    <strong>신규 배송지 입력</strong>
                                    <small class="d-block text-muted">새로운 주소를 직접 입력합니다.</small>
                                </span>
                            </label>
                        </div>
                    </div>
                </div>

                <div class="card border-0 shadow-sm mb-4">
                    <div class="card-header bg-white py-3">
                        <h5 class="mb-0 fw-bold">주문 상품 정보</h5>
                    </div>
                    <div class="card-body p-0">
                        <div class="table-responsive">
                            <table class="table align-middle mb-0">
                                <thead class="table-light">
                                <tr>
                                    <th class="ps-4">상품 정보</th>
                                    <th class="text-center">수량</th>
                                    <th class="text-end pe-4">소계</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="item" items="${checkoutItems}">
                                    <tr>
                                        <td class="ps-4">
                                            <div class="d-flex align-items-center">
                                                <img src="${pageContext.request.contextPath}/resources/uploads/${item.thumbImage}"
                                                     alt="${item.productName}"
                                                     style="width: 60px; height: 60px; object-fit: cover;"
                                                     class="rounded border me-3">
                                                <div>
                                                    <div class="fw-bold">${item.productName}</div>
                                                    <small class="text-muted">단가: <fmt:formatNumber value="${item.unitPrice}" pattern="#,###"/>원</small>
                                                </div>
                                            </div>
                                            <input type="hidden" name="checkoutItems" value="${item.productId}">
                                        </td>
                                        <td class="text-center">${item.quantity}개</td>
                                        <td class="text-end pe-4 fw-bold">
                                            <fmt:formatNumber value="${item.unitPrice * item.quantity}" pattern="#,###"/>원
                                        </td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>

                <div class="card border-0 shadow-sm">
                    <div class="card-header bg-white py-3">
                        <h5 class="mb-0 fw-bold">상세 배송 정보</h5>
                    </div>
                    <div class="card-body p-4">
                        <div class="row g-3">
                            <div class="col-md-6">
                                <label class="form-label">수령인</label>
                                <input type="text" name="receiver_name" class="form-control" value="${sessionScope.user.userName}" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">연락처</label>
                                <input type="text" name="receiver_phone" class="form-control" placeholder="010-0000-0000" required>
                            </div>
                            <div class="col-12">
                                <label class="form-label">배송지 상세 주소</label>
                                <input type="text" name="delivery_address" class="form-control" placeholder="주소를 입력해주세요." required>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-lg-4">
                <div class="card border-0 shadow-sm bg-light p-4 position-sticky" style="top: 20px;">
                    <h5 class="fw-bold mb-4">결제 정보</h5>
                    <div class="d-flex justify-content-between mb-2">
                        <span>주문 총액</span>
                        <span class="fw-bold"><fmt:formatNumber value="${totalPrice}" pattern="#,###"/>원</span>
                    </div>
                    <div class="d-flex justify-content-between mb-4 text-success">
                        <span>배송비</span>
                        <span>무료</span>
                    </div>
                    <hr>
                    <div class="mb-4">
                        <div class="d-flex justify-content-between mb-2 small">
                            <span>현재 보유 포인트</span>
                            <span><fmt:formatNumber value="${sessionScope.user.userPoint}" pattern="#,###"/> P</span>
                        </div>
                        <div class="d-flex justify-content-between mb-2 small text-danger">
                            <span>결제 차감 포인트</span>
                            <span>- <fmt:formatNumber value="${totalPrice}" pattern="#,###"/> P</span>
                        </div>
                        <div class="d-flex justify-content-between fw-bold border-top pt-2 mt-2">
                            <span>잔여 포인트</span>
                            <span class="${sessionScope.user.userPoint < totalPrice ? 'text-danger' : 'text-primary'}">
                                <fmt:formatNumber value="${sessionScope.user.userPoint - totalPrice}" pattern="#,###"/> P
                            </span>
                        </div>
                    </div>
                    <c:choose>
                        <c:when test="${sessionScope.user.userPoint >= totalPrice}">
                            <button type="submit" class="btn btn-primary btn-lg w-100 fw-bold py-3 mt-3">
                                결제하기
                            </button>
                        </c:when>
                        <c:otherwise>
                            <button type="button" class="btn btn-secondary btn-lg w-100 fw-bold py-3 mt-3 disabled">
                                포인트 부족
                            </button>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </form>
</div>