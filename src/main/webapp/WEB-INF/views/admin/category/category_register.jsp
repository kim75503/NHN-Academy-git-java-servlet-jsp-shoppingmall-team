<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<h1>카테고리 등록</h1>

<form method="post" action="${pageContext.request.contextPath}/admin/category/registerAction.do">
    <div>
        <label>카테고리명</label>
        <input type="text" name="categoryName" required>
    </div>

    <div>
        <label>정렬순서</label>
        <input type="number" name="sortOrder" required>
    </div>

    <button type="submit">등록</button>
</form>