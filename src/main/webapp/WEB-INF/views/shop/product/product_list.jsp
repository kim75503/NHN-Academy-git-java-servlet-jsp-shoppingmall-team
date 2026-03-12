<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container py-4">

  <div class="p-4 p-md-5 mb-4 rounded-3 bg-light border">
    <h1 class="display-6 fw-bold mb-2">상품 목록</h1>
    <p class="lead mb-0 text-muted">
      원하는 상품을 선택해 상세 정보를 확인해보세요.
    </p>
  </div>
  <jsp:include page="/WEB-INF/views/shop/common/recent_products.jsp" />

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
                         style="max-height: 100%; object-fit: cover;">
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
                <h5 class="card-title mb-2">${product.productName}</h5>
                <p class="text-muted mb-3">재고 ${product.productStock}개</p>

                  <div class="d-flex gap-2">
                    <a href="${pageContext.request.contextPath}/여기에-선배님-장바구니-매핑"
                       class="btn btn-outline-secondary flex-fill">
                      장바구니
                    </a>

                  <a href="${pageContext.request.contextPath}/product/view.do?productId=${product.productId}"
                     class="btn btn-dark flex-fill">
                    상세보기
                  </a>
                </div>
              </div>
            </div>
          </div>
        </c:forEach>
      </div>

      <div class="d-flex justify-content-center mt-4">
        <nav>
          <ul class="pagination mb-0">
            <c:if test="${currentPage > 1}">
              <li class="page-item">
                <a class="page-link"
                   href="${pageContext.request.contextPath}/product/list.do?page=${currentPage - 1}">
                  이전
                </a>
              </li>
            </c:if>

            <c:forEach begin="1" end="${totalPage}" var="i">
              <li class="page-item ${i == currentPage ? 'active' : ''}">
                <a class="page-link"
                   href="${pageContext.request.contextPath}/product/list.do?page=${i}">
                    ${i}
                </a>
              </li>
            </c:forEach>

            <c:if test="${currentPage < totalPage}">
              <li class="page-item">
                <a class="page-link"
                   href="${pageContext.request.contextPath}/product/list.do?page=${currentPage + 1}">
                  다음
                </a>
              </li>
            </c:if>
          </ul>
        </nav>
      </div>
    </c:when>

    <c:otherwise>
      <div class="text-center py-5 bg-light rounded border">
        <h3 class="h5 mb-2">등록된 상품이 없습니다.</h3>
        <p class="text-muted mb-0">상품이 등록되면 이곳에 표시됩니다.</p>
      </div>
    </c:otherwise>
  </c:choose>

</div>
<jsp:include page="/WEB-INF/views/shop/common/recent_products.jsp" />