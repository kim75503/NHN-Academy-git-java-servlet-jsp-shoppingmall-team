<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/recent-products.css">

<c:if test="${not empty sessionScope.recentProducts}">
  <div id="recentProductsWidget" class="recent-products-widget">
    <div class="recent-card">
      <div class="recent-header">
        <span class="recent-title">최근 본 상품</span>
        <button type="button" class="toggle-btn" onclick="toggleRecentProducts()">−</button>
      </div>

      <div class="recent-body">
        <c:forEach var="recentProduct" items="${sessionScope.recentProducts}">
          <a href="${pageContext.request.contextPath}/product/view.do?productId=${recentProduct.productId}"
             class="text-decoration-none">
            <div class="recent-item">
              <div class="recent-thumb">
                <c:choose>
                  <c:when test="${not empty recentProduct.thumbImage}">
                    <img src="${pageContext.request.contextPath}/resources/uploads/${recentProduct.thumbImage}"
                         alt="${recentProduct.productName}">
                  </c:when>
                  <c:otherwise>
                    <img src="${pageContext.request.contextPath}/resources/no-image.png"
                         alt="no-image">
                  </c:otherwise>
                </c:choose>
              </div>

              <div class="recent-info">
                <div class="recent-name">${recentProduct.productName}</div>
                <div class="recent-price"> <fmt:formatNumber value="${recentProduct.productPrice}" pattern="#,###" /> P</div>
              </div>
            </div>
          </a>
        </c:forEach>
      </div>
    </div>
  </div>

  <script>
    function toggleRecentProducts() {
      const widget = document.getElementById('recentProductsWidget');
      const button = widget.querySelector('.toggle-btn');

      widget.classList.toggle('collapsed');

      if (widget.classList.contains('collapsed')) {
        button.textContent = '+';
      } else {
        button.textContent = '−';
      }
    }
  </script>
</c:if>