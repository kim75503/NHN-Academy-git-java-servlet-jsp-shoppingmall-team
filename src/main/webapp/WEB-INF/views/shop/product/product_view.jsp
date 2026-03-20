<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="container py-4">
    <%-- 상단 네비게이션 --%>
    <div class="mb-4">
        <a href="${pageContext.request.contextPath}/index.do" class="btn btn-outline-secondary btn-sm">
            <i class="bi bi-arrow-left me-1"></i>메인으로
        </a>
    </div>

    <jsp:include page="/WEB-INF/views/shop/common/recent_products.jsp" />

    <div class="row g-4 mt-2">
        <%-- 왼쪽: 상품 이미지 영역 --%>
        <div class="col-lg-6">
            <div class="card border-0 shadow-sm">
                <div class="bg-light d-flex align-items-center justify-content-center rounded"
                     style="min-height: 480px; overflow: hidden;">
                    <c:choose>
                        <c:when test="${not empty product.detailImage}">
                            <img src="data:${product.detailImageType};base64,${product.detailImage}"
                                 alt="${product.productName}"
                                 class="img-fluid"
                                 style="max-height: 100%; object-fit: contain;">
                        </c:when>
                        <c:when test="${not empty product.thumbImage}">
                            <img src="data:${product.thumbImageType};base64,${product.thumbImage}"
                                 alt="${product.productName}"
                                 class="img-fluid"
                                 style="max-height: 100%; object-fit: contain;">
                        </c:when>
                        <c:otherwise>
                            <img src="${pageContext.request.contextPath}/resources/no-image.png"
                                 alt="no-image"
                                 class="img-fluid"
                                 style="max-height: 100%; object-fit: contain; padding: 24px;">
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>

        <%-- 오른쪽: 상품 정보 및 구매 영역 --%>
        <div class="col-lg-6">
            <div class="card border-0 shadow-sm h-100">
                <div class="card-body p-4">
                    <%-- 카테고리 --%>
                    <div class="mb-3">
                        <c:forEach var="category" items="${categories}">
                            <span class="badge bg-secondary me-1">${category.categoryName}</span>
                        </c:forEach>
                    </div>

                    <h1 class="h2 fw-bold mb-3">${product.productName}</h1>

                    <div class="mb-3">
                        <span class="fs-3 fw-bold text-primary">
                            ₩ <fmt:formatNumber value="${product.productPrice}" pattern="#,###"/>
                        </span>
                    </div>

                    <div class="mb-4 text-muted small">
                        상품번호: ${product.productId}
                    </div>

                    <hr>

                    <%-- 재고 상태 --%>
                    <div class="mb-4">
                        <h2 class="h6 fw-bold"><i class="bi bi-box-seam me-1"></i>재고 상태</h2>
                        <c:choose>
                            <c:when test="${product.productStock > 0}">
                                <p class="mb-0">현재 <strong>${product.productStock}</strong>개 남아 있습니다.</p>
                            </c:when>
                            <c:otherwise>
                                <p class="mb-0 text-danger fw-bold">현재 품절된 상품입니다.</p>
                            </c:otherwise>
                        </c:choose>
                    </div>
                    <%-- 구매 제어 영역 --%>
                    <div class="mt-auto">
                        <form id="orderForm">
                            <%-- 파라미터명 수정을 위해 ID 부여 --%>
                            <input type="hidden" id="p_id" name="product_id" value="${product.productId}">

                            <div class="d-flex gap-2 mb-3">
                                <%-- 수량 선택 --%>
                                <div class="input-group" style="width: 140px;">
                                    <span class="input-group-text bg-white">수량</span>
                                    <input type="number" name="quantity" id="quantity" value="1" min="1"
                                           max="${product.productStock}" class="form-control text-center">
                                </div>

                                <c:choose>
                                    <c:when test="${product.productStock > 0}">
                                        <%-- 장바구니 버튼 (POST) --%>
                                        <button type="button" onclick="handleCart()" class="btn btn-outline-dark flex-fill py-3 fw-bold">
                                            <i class="bi bi-cart-plus me-1"></i>장바구니
                                        </button>
                                        <%-- 바로 구매 버튼 (GET) --%>
                                        <button type="button" onclick="handleBuy()" class="btn btn-warning flex-fill py-3 fw-bold">
                                            바로 구매
                                        </button>
                                    </c:when>
                                    <c:otherwise>
                                        <button type="button" class="btn btn-secondary flex-fill py-3 fw-bold disabled w-100">
                                            품절되었습니다
                                        </button>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </form>

                        <%-- 목록으로 버튼 (하단 독립 배치) --%>
                        <div class="d-grid">
                            <a href="${pageContext.request.contextPath}/product/list.do"
                               class="btn btn-outline-secondary py-2 mt-2">
                                <i class="bi bi-list me-1"></i>목록으로 돌아가기
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
            <c:if test="${not empty detailSections}">
                <div class="mt-5">
                    <div class="card border-0 shadow-sm">
                        <div class="card-body p-4 p-md-5">
                            <h2 class="h4 fw-bold mb-4">상품 설명</h2>

                            <c:forEach var="section" items="${detailSections}">
                                <div class="mb-5">
<%--                                    <c:if test="${not empty section.sectionName}">--%>
<%--                                        <h3 class="h5 fw-bold mb-3">${section.sectionName}</h3>--%>
<%--                                    </c:if>--%>

                                    <c:if test="${not empty section.description}">
                                        <p class="text-muted mb-3" style="white-space: pre-line;">
                                                ${section.description}
                                        </p>
                                    </c:if>

                                    <c:if test="${not empty section.descriptionImage}">
                                        <div class="text-center">
                                            <img src="data:${section.descriptionImageType};base64,${section.descriptionImage}"
                                                 alt="${section.sectionName}"
                                                 class="img-fluid rounded"
                                                 style="max-width: 100%; height: auto;">
                                        </div>
                                    </c:if>
                                </div>

                                <c:if test="${not empty section and not section.equals(detailSections[detailSections.size()-1])}">
                                    <hr>
                                </c:if>
                            </c:forEach>
                        </div>
                    </div>
                </div>
            </c:if>
    </div>
</div>

<script>
    const form = document.getElementById('orderForm');
    const pIdInput = document.getElementById('p_id');

    // 장바구니 추가 로직 (POST)
    function handleCart() {
        // 장바구니 컨트롤러는 'product_id'라는 파라미터명을 쓴다고 가정
        pIdInput.name = "product_id";
        form.method = "POST";
        form.action = "${pageContext.request.contextPath}/cart/add.do";
        form.submit();
    }

    // 바로 구매 로직 (GET)
    function handleBuy() {
        // 주문 폼 컨트롤러는 'productIds'라는 파라미터명을 쓴다고 가정
        pIdInput.name = "productIds";
        form.method = "GET";
        form.action = "${pageContext.request.contextPath}/order/form.do";
        form.submit();
    }
</script>