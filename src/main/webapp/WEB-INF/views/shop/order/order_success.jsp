<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="container py-5" style="min-height: 600px;">
    <div class="row justify-content-center">
        <div class="col-md-8 col-lg-6 text-center">

            <div class="mb-5">
                <div class="display-1 text-success mb-3">
                    <i class="bi bi-check-circle-fill"></i>
                </div>
                <h2 class="fw-bold">주문이 완료되었습니다!</h2>
                <p class="text-muted">고객님의 주문이 정상적으로 접수되어 곧 배송을 시작합니다.</p>
            </div>

            <div class="card border-0 shadow-sm mb-5 text-start">
                <div class="card-header bg-white py-3 border-bottom-0">
                    <h5 class="mb-0 fw-bold">주문 요약</h5>
                </div>
                <div class="card-body px-4">
                    <div class="d-flex justify-content-between mb-3 pb-3 border-bottom">
                        <span class="text-muted">주문 번호</span>
                        <span class="fw-bold text-primary">${order.orderNumber}</span>
                    </div>

                    <div class="d-flex justify-content-between mb-3">
                        <span class="text-muted">최종 결제 금액</span>
                        <span class="fw-bold fs-5">
                            <fmt:formatNumber value="${order.totalAmount}" pattern="#,###"/>원
                        </span>
                    </div>

                    <div class="bg-light rounded p-3 mt-4 border-start border-4 border-success">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <small class="text-muted d-block mb-1">구매 혜택 적립</small>
                                <span class="fw-bold text-success">
                                    + <fmt:formatNumber value="${rewardPoint}" pattern="#,###"/> P 적립 완료
                                </span>
                            </div>
                            <div class="text-success fs-3">
                                <i class="bi bi-gift"></i>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="mb-5 py-3 border-top border-bottom">
                <p class="small text-muted mb-1">배송지 정보 및 주문 상세 내역은</p>
                <p class="small text-muted mb-0"><strong>마이페이지 > 내 주문 내역</strong>에서 확인하실 수 있습니다.</p>
            </div>

            <div class="d-grid gap-3 d-sm-flex justify-content-sm-center">
                <a href="${pageContext.request.contextPath}/index.do" class="btn btn-outline-dark btn-lg px-5">
                    쇼핑 계속하기
                </a>
                <a href="${pageContext.request.contextPath}/mypage/order-list.do" class="btn btn-primary btn-lg px-5">
                    주문 내역 보기
                </a>
            </div>

        </div>
    </div>
</div>

<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">