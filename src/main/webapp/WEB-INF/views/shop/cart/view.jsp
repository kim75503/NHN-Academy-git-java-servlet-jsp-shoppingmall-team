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
        <c:when test="${not empty cartItems}">
            <div class="row g-4">
                <div class="col-lg-8">
                    <div class="card border-0 shadow-sm">
                        <div class="table-responsive">
                            <table class="table align-middle mb-0">
                                <thead class="table-light">
                                <tr>
                                    <th class="ps-4" style="width: 50px;">
                                        <input type="checkbox" class="form-check-input" id="selectAll" checked>
                                    </th>
                                    <th>상품 정보</th>
                                    <th class="text-center">가격</th>
                                    <th class="text-center" style="width: 150px;">수량</th>
                                    <th class="text-center">소계</th>
                                    <th class="text-center">삭제</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="item" items="${cartItems}">
                                    <tr class="cart-item-row"
                                        data-id="${item.productId}"
                                        data-price="${item.price}"
                                        data-quantity="${item.quantity}">
                                        <td class="ps-4">
                                            <input type="checkbox" name="checkoutItems" class="form-check-input item-checkbox" value="${item.productId}" checked>
                                        </td>
                                        <td>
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
                    <div class="card border-0 shadow-sm p-4 bg-light position-sticky" style="top: 20px;">
                        <h5 class="fw-bold mb-4">주문 요약</h5>
                        <div class="d-flex justify-content-between mb-3">
                            <span>선택 상품 수</span>
                            <span id="selectedCount">0</span>
                        </div>
                        <div class="d-flex justify-content-between mb-3">
                            <span>상품 금액</span>
                            <span id="displayTotalPrice">0원</span>
                        </div>
                        <div class="d-flex justify-content-between mb-3 text-success">
                            <span>배송비</span>
                            <span>무료</span>
                        </div>
                        <hr>
                        <div class="d-flex justify-content-between mb-4">
                            <span class="fw-bold fs-5">총 결제 금액</span>
                            <span class="fw-bold fs-5 text-primary" id="finalTotalPrice">0원</span>
                        </div>

                            <%-- 자바스크립트 함수 호출로 변경 --%>
                        <button type="button" onclick="orderSelected()" class="btn btn-warning btn-lg w-100 fw-bold">
                            선택 상품 주문하기
                        </button>
                    </div>
                </div>
            </div>
        </c:when>

        <c:otherwise>
            <div class="text-center py-5">
                <i class="bi bi-cart-x display-1 text-light mb-4 d-block"></i>
                <h4 class="text-muted">장바구니에 담긴 상품이 없습니다.</h4>
                <a href="/index.do" class="btn btn-primary px-5 py-2 mt-3">쇼핑하러 가기</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<script>
    // 1. 초기 계산 실행
    document.addEventListener('DOMContentLoaded', updateSummary);

    // 2. 전체 선택/해제 로직
    document.getElementById('selectAll').addEventListener('change', function() {
        const isChecked = this.checked;
        document.querySelectorAll('.item-checkbox').forEach(cb => {
            cb.checked = isChecked;
        });
        updateSummary();
    });

    // 3. 개별 체크박스 변경 시 요약 업데이트
    document.querySelectorAll('.item-checkbox').forEach(cb => {
        cb.addEventListener('change', updateSummary);
    });

    // 4. 금액 및 수량 요약 업데이트 함수
    function updateSummary() {
        let total = 0;
        let count = 0;

        document.querySelectorAll('.item-checkbox:checked').forEach(cb => {
            const row = cb.closest('.cart-item-row');
            const price = parseInt(row.dataset.price);
            const quantity = parseInt(row.dataset.quantity);
            total += (price * quantity);
            count++;
        });

        document.getElementById('selectedCount').innerText = count + '개';
        document.getElementById('displayTotalPrice').innerText = total.toLocaleString() + '원';
        document.getElementById('finalTotalPrice').innerText = total.toLocaleString() + '원';
    }

    // 5. 선택 상품 주문 실행 (Controller로 ID 목록 전송)
    function orderSelected() {
        const checkedItems = document.querySelectorAll('.item-checkbox:checked');

        if (checkedItems.length === 0) {
            alert('주문할 상품을 하나 이상 선택해주세요.');
            return;
        }

        // 선택된 ID들을 쿼리 스트링으로 변환 (?productIds=1&productIds=5)
        const params = new URLSearchParams();
        checkedItems.forEach(cb => {
            params.append('productIds', cb.value);
        });

        location.href = "/order/form.do?" + params.toString();
    }
</script>