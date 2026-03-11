<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h1>상품 목록 관리</h1>

<a href="${pageContext.request.contextPath}/admin/product/register.do">상품 등록</a>

<table border="1">
  <thead>
  <tr>
    <th>ID</th>
    <th>상품명</th>
    <th>가격</th>
    <th>재고</th>
    <th>썸네일</th>
    <th>관리</th>
  </tr>
  </thead>
  <tbody>
  <c:forEach var="product" items="${productPage.content}">
    <tr>
      <td>${product.productId}</td>
      <td>${product.productName}</td>
      <td>${product.productPrice}</td>
      <td>${product.productStock}</td>
      <td>
        <c:choose>
          <c:when test="${not empty product.thumbImage}">
            <img src="${pageContext.request.contextPath}/resources/uploads/${product.thumbImage}" width="80">
          </c:when>
          <c:otherwise>
            <img src="${pageContext.request.contextPath}/resources/no-image.png" width="80">
          </c:otherwise>
        </c:choose>
      </td>
      <td>
        <a href="${pageContext.request.contextPath}/admin/product/update.do?productId=${product.productId}">수정</a>

        <form method="post" action="${pageContext.request.contextPath}/admin/product/deleteAction.do" style="display:inline;">
          <input type="hidden" name="productId" value="${product.productId}">
          <button type="submit">삭제</button>
        </form>
      </td>
    </tr>
  </c:forEach>
  </tbody>
</table>

<div style="margin-top:20px;">
  <c:if test="${currentPage > 1}">
    <a href="${pageContext.request.contextPath}/admin/product/list.do?page=${currentPage - 1}">이전</a>
  </c:if>

  <c:forEach begin="1" end="${totalPage}" var="i">
    <a href="${pageContext.request.contextPath}/admin/product/list.do?page=${i}">[${i}]</a>
  </c:forEach>

  <c:if test="${currentPage < totalPage}">
    <a href="${pageContext.request.contextPath}/admin/product/list.do?page=${currentPage + 1}">다음</a>
  </c:if>
</div>