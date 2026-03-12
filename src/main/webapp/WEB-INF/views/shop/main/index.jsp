<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container py-4">

    <%-- 상단 헤더 섹션 --%>
    <div class="p-4 p-md-5 mb-4 rounded-3 bg-light border">
        <h3 class="display-6 fw-bold mb-2">상품 목록</h3>
        <p class="lead mb-0 text-muted">
            원하는 상품을 선택해 상세 정보를 확인하고 장바구니에 담아보세요.
        </p>
    </div>

    <c:choose>
        <%-- 상품이 있을 때 --%>
        <c:when test="${not empty productPage.content}">
            <%-- 인덱스 페이지의 그리드 스타일 적용 (row-cols-md-3) --%>
            <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 g-3">
                <c:forEach var="product" items="${productPage.content}">
                    <div class="col">
                        <div class="card shadow-sm h-100">
                                <%-- 이미지 영역 --%>
                            <div class="bg-light d-flex align-items-center justify-content-center"
                                 style="height: 225px; overflow: hidden;">
                                <c:choose>
                                    <c:when test="${not empty product.thumbImage}">
                                        <img src="${pageContext.request.contextPath}/resources/uploads/${product.thumbImage}"
                                             alt="${product.productName}"
                                             class="card-img-top"
                                             style="height: 100%; width: 100%; object-fit: cover;">
                                    </c:when>
                                    <c:otherwise>
                                        <svg class="bd-placeholder-img card-img-top" width="100%" height="100%" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Placeholder: Thumbnail" preserveAspectRatio="xMidYMid slice" focusable="false">
                                            <title>No Image</title>
                                            <rect width="100%" height="100%" fill="#55595c"></rect>
                                            <text x="50%" y="50%" fill="#eceeef" dy=".3em">No Image</text>
                                        </svg>
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <div class="card-body d-flex flex-column">
                                <h5 class="card-title text-truncate">${product.productName}</h5>
                                <p class="card-text text-muted small">
                                    재고: ${product.productStock}개 | 가격: ${product.price}원
                                </p>

                                <div class="d-flex justify-content-between align-items-center mt-auto">
                                    <div class="btn-group">
                                            <%-- 장바구니 추가 매핑 --%>
                                        <a href="${pageContext.request.contextPath}/cart/add.do?product_id=${product.productId}"
                                           class="btn btn-sm btn-outline-secondary">
                                            장바구니
                                        </a>
                                            <%-- 상세보기 매핑 --%>
                                        <a href="${pageContext.request.contextPath}/product/view.do?productId=${product.productId}"
                                           class="btn btn-sm btn-outline-dark">
                                            상세보기
                                        </a>
                                    </div>
                                    <small class="text-muted">NEW</small>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <%-- 페이지네이션 --%>
            <div class="d-flex justify-content-center mt-5">
                <nav>
                    <ul class="pagination">
                        <c:if test="${currentPage > 1}">
                            <li class="page-item">
                                <a class="page-link text-dark" href="?page=${currentPage - 1}">이전</a>
                            </li>
                        </c:if>
                        <c:forEach begin="1" end="${totalPage}" var="i">
                            <li class="page-item ${i == currentPage ? 'active' : ''}">
                                <a class="page-link ${i == currentPage ? 'bg-dark border-dark' : 'text-dark'}" href="?page=${i}">${i}</a>
                            </li>
                        </c:forEach>
                        <c:if test="${currentPage < totalPage}">
                            <li class="page-item">
                                <a class="page-link text-dark" href="?page=${currentPage + 1}">다음</a>
                            </li>
                        </c:if>
                    </ul>
                </nav>
            </div>
        </c:when>

        <%-- 상품이 없을 때 --%>
        <c:otherwise>
            <div class="text-center py-5 bg-light rounded border">
                <h3 class="h5 mb-2">등록된 상품이 없습니다.</h3>
                <p class="text-muted mb-0">새로운 상품을 준비 중입니다.</p>
            </div>
        </c:otherwise>
    </c:choose>

    <%-- 최근 본 상품 (하단에 한 번만 포함) --%>
    <hr class="my-5">
    <jsp:include page="/WEB-INF/views/shop/common/recent_products.jsp" />

</div>