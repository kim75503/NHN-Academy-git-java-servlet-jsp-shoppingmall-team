<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="container py-4">

  <div class="p-4 p-md-5 mb-4 rounded-3 bg-light border">
    <div class="row align-items-center">
      <div class="col-lg-8">
        <h1 class="display-6 fw-bold mb-2">상품 목록 관리</h1>
        <p class="lead mb-0 text-muted">
          등록된 상품을 확인하고 수정, 삭제할 수 있습니다.
        </p>
      </div>
      <div class="col-lg-4 text-lg-end mt-3 mt-lg-0">
        <a href="${pageContext.request.contextPath}/admin/product/register.do"
           class="btn btn-dark">
          상품 등록
        </a>
      </div>
    </div>
  </div>

  <div class="card shadow-sm border-0">
    <div class="card-body">
      <div class="d-flex justify-content-between align-items-center mb-3">
        <h2 class="h4 mb-0">상품 목록</h2>
        <small class="text-muted">총 ${productPage.totalCount}개</small>
      </div>

      <c:choose>
        <c:when test="${not empty productPage.content}">
          <div class="table-responsive">
            <table class="table table-hover align-middle">
              <thead class="table-light">
              <tr>
                <th>ID</th>
                <th>상품명</th>
                <th>가격</th>
                <th>재고</th>
                <th>썸네일</th>
                <th class="text-center">관리</th>
              </tr>
              </thead>
              <tbody>
              <c:forEach var="product" items="${productPage.content}">
                <tr>
                  <td>${product.productId}</td>
                  <td class="fw-semibold">${product.productName}</td>
                  <td><fmt:formatNumber value="${product.productPrice}" pattern="#,###" /> P</td>
                  <td>${product.productStock}</td>
                  <td>
                    <div class="bg-light rounded d-flex align-items-center justify-content-center"
                         style="width:90px; height:90px; overflow:hidden;">
                      <c:choose>
                        <c:when test="${not empty product.thumbImage}">
                          <img src="data:${product.thumbImageType};base64,${product.thumbImage}"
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
                  </td>
                  <td class="text-center">
                    <a href="${pageContext.request.contextPath}/admin/product/update.do?productId=${product.productId}"
                       class="btn btn-sm btn-outline-secondary me-1">
                      수정
                    </a>

                    <form method="post"
                          action="${pageContext.request.contextPath}/admin/product/deleteAction.do"
                          style="display:inline;">
                      <input type="hidden" name="productId" value="${product.productId}">
                      <button type="submit" class="btn btn-sm btn-outline-dark">
                        삭제
                      </button>
                    </form>
                  </td>
                </tr>
              </c:forEach>
              </tbody>
            </table>
          </div>

          <div class="d-flex justify-content-center mt-4">
            <nav>
              <ul class="pagination mb-0">
                <c:if test="${currentPage > 1}">
                  <li class="page-item">
                    <a class="page-link"
                       href="${pageContext.request.contextPath}/admin/product/list.do?page=${currentPage - 1}">
                      이전
                    </a>
                  </li>
                </c:if>

                <c:forEach begin="1" end="${totalPage}" var="i">
                  <li class="page-item ${i == currentPage ? 'active' : ''}">
                    <a class="page-link"
                       href="${pageContext.request.contextPath}/admin/product/list.do?page=${i}">
                        ${i}
                    </a>
                  </li>
                </c:forEach>

                <c:if test="${currentPage < totalPage}">
                  <li class="page-item">
                    <a class="page-link"
                       href="${pageContext.request.contextPath}/admin/product/list.do?page=${currentPage + 1}">
                      다음
                    </a>
                  </li>
                </c:if>
              </ul>
            </nav>
          </div>
        </c:when>

        <c:otherwise>
          <div class="text-center py-5">
            <h3 class="h5 mb-2">등록된 상품이 없습니다.</h3>
            <p class="text-muted mb-3">먼저 상품을 등록해 주세요.</p>
            <a href="${pageContext.request.contextPath}/admin/product/register.do"
               class="btn btn-dark">
              상품 등록하기
            </a>
          </div>
        </c:otherwise>
      </c:choose>
    </div>
  </div>

</div>