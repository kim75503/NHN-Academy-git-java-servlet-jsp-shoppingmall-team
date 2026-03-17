<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/product-list.css">

<div class="container py-4">

    <div class="p-4 p-md-5 mb-4 rounded-3 bg-light border">
        <h3 class="display-6 fw-bold mb-2">상품 목록</h3>
        <p class="lead mb-0 text-muted">
            원하는 상품을 선택해 상세 정보를 확인하고 장바구니에 담아보세요.
        </p>
    </div>

    <div class="category-filter-wrap mt-4 mb-4">
        <form method="get"
              action="${pageContext.request.contextPath}/product/list.do"
              class="category-filter-form">
            <c:if test="${not empty keyword}">
                <input type="hidden" name="keyword" value="${keyword}">
            </c:if>
            <a href="${pageContext.request.contextPath}/product/list.do"
               class="btn ${empty selectedCategoryIds ? 'btn-dark' : 'btn-outline-dark'} category-fixed-btn">
                전체
            </a>
            <button type="submit" class="btn btn-dark category-fixed-btn">
                적용
            </button>
            <div class="category-scroll">
                <c:forEach var="category" items="${categories}">
                    <div class="form-check-inline m-0">
                        <input class="btn-check"
                               type="checkbox"
                               name="categoryId"
                               value="${category.categoryId}"
                               id="category-${category.categoryId}"
                               <c:if test="${selectedCategoryIds != null && selectedCategoryIds.contains(category.categoryId)}">checked</c:if>>
                        <label class="btn btn-outline-dark category-chip"
                               for="category-${category.categoryId}">
                                ${category.categoryName}
                        </label>
                    </div>
                </c:forEach>
            </div>
        </form>
    </div>

    <c:if test="${not empty keyword or not empty selectedCategoryIds}">
        <div class="alert alert-light border d-flex flex-wrap align-items-center gap-2 mb-4">
            <span class="fw-bold text-dark">검색어:</span>

            <c:if test="${not empty keyword}">
            <span class="badge bg-dark">
                 ${keyword}
            </span>
            </c:if>

            <c:if test="${not empty selectedCategoryIds}">
            <span class="badge bg-secondary">
                카테고리 ${selectedCategoryIds.size()}개 선택
            </span>
            </c:if>

            <a href="${pageContext.request.contextPath}/product/list.do"
               class="btn btn-sm btn-outline-secondary ms-auto">
                조건 초기화
            </a>
        </div>
    </c:if>

    <c:if test="${not empty keyword}">
        <div class="alert alert-light border mb-4">
            <strong>'${keyword}'</strong> 검색 결과입니다.
        </div>
    </c:if>

    <c:if test="${recommendedCategory != null && not empty recommendedProducts}">
        <div class="mb-5">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h4 class="fw-bold mb-0">관련 카테고리 추천</h4>
                <span class="badge bg-dark">${recommendedCategory.categoryName}</span>
            </div>

            <div class="row row-cols-1 row-cols-sm-2 row-cols-lg-4 g-3">
                <c:forEach var="recommendedProduct" items="${recommendedProducts}">
                    <div class="col">
                        <div class="card h-100 shadow-sm border-0">
                            <div class="bg-light d-flex align-items-center justify-content-center"
                                 style="height: 180px; overflow: hidden;">
                                <c:choose>
                                    <c:when test="${not empty recommendedProduct.thumbImage}">
                                        <img src="${pageContext.request.contextPath}/resources/uploads/${recommendedProduct.thumbImage}"
                                             alt="${recommendedProduct.productName}"
                                             class="img-fluid"
                                             style="height: 100%; width: 100%; object-fit: cover;">
                                    </c:when>
                                    <c:otherwise>
                                        <img src="${pageContext.request.contextPath}/resources/no-image.png"
                                             alt="no-image"
                                             class="img-fluid"
                                             style="max-height: 100%; object-fit: contain; padding: 16px;">
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <div class="card-body d-flex flex-column">
                                <h6 class="card-title text-truncate">${recommendedProduct.productName}</h6>
                                <p class="text-danger fw-bold mb-3">
                                    <fmt:formatNumber value="${recommendedProduct.productPrice}" pattern="#,###" />P
                                </p>

                                <c:url var="recommendedViewUrl" value="/product/view.do">
                                    <c:param name="productId" value="${recommendedProduct.productId}" />
                                    <c:param name="page" value="${currentPage}" />

                                    <c:if test="${not empty selectedCategoryIds}">
                                        <c:forEach var="selectedCategoryId" items="${selectedCategoryIds}">
                                            <c:param name="categoryId" value="${selectedCategoryId}" />
                                        </c:forEach>
                                    </c:if>

                                    <c:if test="${not empty keyword}">
                                        <c:param name="keyword" value="${keyword}" />
                                    </c:if>
                                </c:url>

                                <a href="${pageContext.request.contextPath}${recommendedViewUrl}"
                                   class="btn btn-outline-dark mt-auto">
                                    상세보기
                                </a>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </c:if>

    <jsp:include page="/WEB-INF/views/shop/common/recent_products.jsp" />
    <hr class="my-4">

    <c:choose>
        <c:when test="${not empty productPage.content}">
            <div class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 g-4">
                <c:forEach var="product" items="${productPage.content}">
                    <div class="col">
                        <div class="card h-100 shadow-sm border-0">
                            <div class="bg-light d-flex align-items-center justify-content-center"
                                 style="height: 260px; overflow: hidden;">
                                <c:choose>
                                    <c:when test="${not empty product.thumbImage}">
                                        <img src="${pageContext.request.contextPath}/resources/uploads/${product.thumbImage}"
                                             alt="${product.productName}"
                                             class="img-fluid"
                                             style="height: 100%; width: 100%; object-fit: cover;">
                                    </c:when>
                                    <c:otherwise>
                                        <img src="${pageContext.request.contextPath}/resources/no-image.png"
                                             alt="no-image"
                                             class="img-fluid"
                                             style="max-height: 100%; object-fit: contain; padding: 20px;">
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <div class="card-body d-flex flex-column">
                                <h5 class="card-title mb-1 text-truncate">${product.productName}</h5>
                                <p class="text-danger fw-bold mb-2">
                                    <fmt:formatNumber value="${product.productPrice}" pattern="#,###" />P
                                </p>
                                <p class="text-muted small mb-3">재고 ${product.productStock}개</p>

                                <div class="mt-auto d-flex gap-2">
                                    <form action="${pageContext.request.contextPath}/cart/add.do"
                                          method="post"
                                          class="flex-fill m-0"
                                          onsubmit="return addCart(this);">
                                        <input type="hidden" name="product_id" value="${product.productId}">
                                        <input type="hidden" name="quantity" value="1">
                                        <button type="submit" class="btn btn-outline-secondary w-100">
                                            장바구니
                                        </button>
                                    </form>

                                    <c:url var="viewUrl" value="/product/view.do">
                                        <c:param name="productId" value="${product.productId}" />
                                        <c:if test="${not empty selectedCategoryIds}">
                                            <c:forEach var="selectedCategoryId" items="${selectedCategoryIds}">
                                                <c:param name="categoryId" value="${selectedCategoryId}" />
                                            </c:forEach>
                                        </c:if>
                                        <c:if test="${not empty keyword}">
                                            <c:param name="keyword" value="${keyword}" />
                                        </c:if>
                                        <c:param name="page" value="${currentPage}" />
                                    </c:url>

                                    <a href="${pageContext.request.contextPath}${viewUrl}"
                                       class="btn btn-dark flex-fill">
                                        상세보기
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <c:if test="${totalPage > 1}">
                <div class="d-flex justify-content-center mt-5">
                    <nav>
                        <ul class="pagination mb-0">

                            <c:if test="${currentPage > 1}">
                                <c:url var="prevUrl" value="/product/list.do">
                                    <c:param name="page" value="${currentPage - 1}" />
                                    <c:if test="${not empty selectedCategoryIds}">
                                        <c:forEach var="selectedCategoryId" items="${selectedCategoryIds}">
                                            <c:param name="categoryId" value="${selectedCategoryId}" />
                                        </c:forEach>
                                    </c:if>
                                    <c:if test="${not empty keyword}">
                                        <c:param name="keyword" value="${keyword}" />
                                    </c:if>
                                </c:url>
                                <li class="page-item">
                                    <a class="page-link text-dark"
                                       href="${pageContext.request.contextPath}${prevUrl}">
                                        이전
                                    </a>
                                </li>
                            </c:if>

                            <c:forEach begin="1" end="${totalPage}" var="i">
                                <c:url var="pageUrl" value="/product/list.do">
                                    <c:param name="page" value="${i}" />
                                    <c:if test="${not empty selectedCategoryIds}">
                                        <c:forEach var="selectedCategoryId" items="${selectedCategoryIds}">
                                            <c:param name="categoryId" value="${selectedCategoryId}" />
                                        </c:forEach>
                                    </c:if>
                                    <c:if test="${not empty keyword}">
                                        <c:param name="keyword" value="${keyword}" />
                                    </c:if>
                                </c:url>

                                <li class="page-item ${i == currentPage ? 'active' : ''}">
                                    <a class="page-link ${i == currentPage ? 'bg-dark border-dark text-white' : 'text-dark'}"
                                       href="${pageContext.request.contextPath}${pageUrl}">
                                            ${i}
                                    </a>
                                </li>
                            </c:forEach>

                            <c:if test="${currentPage < totalPage}">
                                <c:url var="nextUrl" value="/product/list.do">
                                    <c:param name="page" value="${currentPage + 1}" />
                                    <c:if test="${not empty selectedCategoryIds}">
                                        <c:forEach var="selectedCategoryId" items="${selectedCategoryIds}">
                                            <c:param name="categoryId" value="${selectedCategoryId}" />
                                        </c:forEach>
                                    </c:if>
                                    <c:if test="${not empty keyword}">
                                        <c:param name="keyword" value="${keyword}" />
                                    </c:if>
                                </c:url>
                                <li class="page-item">
                                    <a class="page-link text-dark"
                                       href="${pageContext.request.contextPath}${nextUrl}">
                                        다음
                                    </a>
                                </li>
                            </c:if>

                        </ul>
                    </nav>
                </div>
            </c:if>
        </c:when>

        <c:otherwise>
            <div class="text-center py-5 bg-light rounded border">
                <h3 class="h5 mb-2">등록된 상품이 없습니다.</h3>
                <p class="text-muted mb-0">상품이 등록되면 이곳에 표시됩니다.</p>
            </div>
        </c:otherwise>
    </c:choose>

</div>

<script>
    function addCart(form) {
        const formData = new FormData(form);
        const url = form.action;

        fetch(url, {
            method: 'POST',
            body: new URLSearchParams(formData)
        })
            .then(response => {
                if (response.ok) {
                    if (confirm("상품이 장바구니에 담겼습니다.\n장바구니로 이동하시겠습니까?")) {
                        location.href = "${pageContext.request.contextPath}/cart/view.do";
                    } else {
                        console.log("계속 쇼핑하기 선택");
                    }
                } else {
                    alert("장바구니 담기에 실패했습니다. 다시 시도해주세요.");
                }
            })
            .catch(error => {
                console.error('Error:', error);
                alert("오류가 발생했습니다.");
            });

        return false;
    }
</script>