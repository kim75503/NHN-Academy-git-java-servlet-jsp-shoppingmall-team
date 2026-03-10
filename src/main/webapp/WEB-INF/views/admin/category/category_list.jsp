<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h1>카테고리 목록</h1>

<a href="${pageContext.request.contextPath}/admin/category/register.do">카테고리 등록</a>

<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>카테고리명</th>
        <th>정렬순서</th>
        <th>관리</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="category" items="${categories}">
        <tr>
            <td>${category.categoryId}</td>
            <td>${category.categoryName}</td>
            <td>${category.sortOrder}</td>
            <td>
                <a href="${pageContext.request.contextPath}/admin/category/update.do?categoryId=${category.categoryId}">수정</a>

                <form method="post" action="${pageContext.request.contextPath}/admin/category/deleteAction.do" style="display:inline;">
                    <input type="hidden" name="categoryId" value="${category.categoryId}">
                    <button type="submit">삭제</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>