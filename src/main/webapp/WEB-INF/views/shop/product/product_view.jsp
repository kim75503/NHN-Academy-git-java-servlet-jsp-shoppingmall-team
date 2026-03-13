<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<div class="container py-4">

  <div class="mb-4">
    <a href="${pageContext.request.contextPath}/index.do" class="btn btn-outline-secondary btn-sm">
      ← 메인으로
    </a>
  </div>
  <jsp:include page="/WEB-INF/views/shop/common/recent_products.jsp" />
  <div class="row g-4">

    <div class="col-lg-6">
      <div class="card border-0 shadow-sm">
        <div class="bg-light d-flex align-items-center justify-content-center rounded"
             style="min-height: 480px; overflow: hidden;">
          <c:choose>
            <c:when test="${not empty product.detailImage}">
              <img src="${pageContext.request.contextPath}/resources/uploads/${product.detailImage}"
                   alt="${product.productName}"
                   class="img-fluid"
                   style="height: 90%; width: 90%; object-fit: cover;">
            </c:when>
            <c:when test="${not empty product.thumbImage}">
              <img src="${pageContext.request.contextPath}/resources/uploads/${product.thumbImage}"
                   alt="${product.productName}"
                   class="img-fluid"
                   style="height: 90%; width: 90%; object-fit: cover;">
            </c:when>
            <c:otherwise>
              <img src="${pageContext.request.contextPath}/resources/no-image.png"
                   alt="no-image"
                   class="img-fluid"
                   style="height: 90%; width: 90%; object-fit: cover;">
            </c:otherwise>
          </c:choose>
        </div>
      </div>
    </div>

    <div class="col-lg-6">
      <div class="card border-0 shadow-sm h-100">
        <div class="card-body p-4">

          <div class="mb-3">
            <c:forEach var="category" items="${categories}">
              <span class="badge bg-secondary me-1">${category.categoryName}</span>
            </c:forEach>
          </div>

          <h1 class="h2 fw-bold mb-3">${product.productName}</h1>

          <span class="fs-3 fw-bold text-dark">
             <fmt:formatNumber value="${product.productPrice}" pattern="#,###" />P
          </span>

          <div class="mb-4 text-muted">
            상품번호: ${product.productId}
          </div>

          <hr>

          <div class="mb-3">
            <h2 class="h6 fw-bold">재고 상태</h2>
            <c:choose>
              <c:when test="${product.productStock > 0}">
                <p class="mb-0">
                  현재 <strong>${product.productStock}</strong>개 남아 있습니다.
                </p>
              </c:when>
              <c:otherwise>
                <p class="mb-0 text-danger">현재 품절된 상품입니다.</p>
              </c:otherwise>
            </c:choose>
          </div>

          <div class="mb-4">
            <h2 class="h6 fw-bold">상품 안내</h2>
            <p class="text-muted mb-0">
              등록된 상품 정보와 이미지를 확인할 수 있습니다.
              추후 이 영역에는 상품 설명, 배송 정보, 최근 본 상품 연동 기능을 확장할 수 있습니다.
            </p>
          </div>

          <div class="d-grid gap-2 d-md-flex">
            <button type="button" class="btn btn-dark flex-fill" disabled>
              장바구니
            </button>
            <c:url var="backToListUrl" value="/product/list.do">
              <c:if test="${not empty currentPageFromList}">
                <c:param name="page" value="${currentPageFromList}" />
              </c:if>

              <c:if test="${not empty selectedCategoryIds}">
                <c:forEach var="selectedCategoryId" items="${selectedCategoryIds}">
                  <c:param name="categoryId" value="${selectedCategoryId}" />
                </c:forEach>
              </c:if>

              <c:if test="${not empty keyword}">
                <c:param name="keyword" value="${keyword}" />
              </c:if>
            </c:url>

            <a href="${pageContext.request.contextPath}${backToListUrl}"
               class="btn btn-outline-secondary flex-fill">
              목록으로
            </a>
          </div>

        </div>
      </div>
    </div>

  </div>

</div>
