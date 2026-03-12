<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:if test="${not empty sessionScope.recentProducts}">
  <div style="
        position: fixed;
        right: 24px;
        top: 50%;
        transform: translateY(-50%);
        width: 220px;
        z-index: 999;
    ">
    <div class="card shadow border-0">
      <div class="card-header bg-dark text-white fw-bold">
        최근 본 상품
      </div>
      <div class="card-body p-2" style="max-height: 420px; overflow-y: auto;">
        <c:forEach var="recentProduct" items="${sessionScope.recentProducts}">
          <a href="${pageContext.request.contextPath}/product/view.do?productId=${recentProduct.productId}"
             class="text-decoration-none text-dark">
            <div class="d-flex align-items-center gap-2 mb-2 p-2 rounded"
                 style="background:#f8f9fa;">
              <div class="bg-white border rounded d-flex align-items-center justify-content-center"
                   style="width:60px; height:60px; overflow:hidden;">
                <c:choose>
                  <c:when test="${not empty recentProduct.thumbImage}">
                    <img src="${pageContext.request.contextPath}/resources/uploads/${recentProduct.thumbImage}"
                         alt="${recentProduct.productName}"
                         style="max-width:100%; max-height:100%; object-fit:cover;">
                  </c:when>
                  <c:otherwise>
                    <img src="${pageContext.request.contextPath}/resources/no-image.png"
                         alt="no-image"
                         style="max-width:100%; max-height:100%; object-fit:contain; padding:4px;">
                  </c:otherwise>
                </c:choose>
              </div>
              <div style="min-width:0;">
                <div class="fw-semibold text-truncate">${recentProduct.productName}</div>
                <small class="text-muted">₩ ${recentProduct.productPrice}</small>
              </div>
            </div>
          </a>
        </c:forEach>
      </div>
    </div>
  </div>
</c:if>