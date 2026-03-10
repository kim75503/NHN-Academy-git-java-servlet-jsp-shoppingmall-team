<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<h1>카테고리 수정</h1>

<form method="post" action="${pageContext.request.contextPath}/admin/category/updateAction.do">
  <input type="hidden" name="categoryId" value="${category.categoryId}">

  <div>
    <label>카테고리명</label>
    <input type="text" name="categoryName" value="${category.categoryName}" required>
  </div>

  <div>
    <label>정렬순서</label>
    <input type="number" name="sortOrder" value="${category.sortOrder}" required>
  </div>

  <button type="submit">수정</button>
</form>