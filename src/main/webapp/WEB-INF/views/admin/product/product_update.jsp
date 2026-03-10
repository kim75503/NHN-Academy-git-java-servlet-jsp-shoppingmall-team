<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h2>상품 수정</h2>

<form method="post" action="${pageContext.request.contextPath}/admin/product/updateAction.do">
    <input type="hidden" name="productId" value="${product.productId}">

    <div>
        <label>상품명</label>
        <input type="text" name="productName" value="${product.productName}" required>
    </div>

    <div>
        <label>가격</label>
        <input type="number" name="productPrice" value="${product.productPrice}" required>
    </div>

    <div>
        <label>재고</label>
        <input type="number" name="productStock" value="${product.productStock}" required>
    </div>

    <div>
        <label>썸네일 이미지</label>
        <input type="text" name="thumbImage" value="${product.thumbImage}">
    </div>

    <div>
        <label>상세 이미지</label>
        <input type="text" name="detailImage" value="${product.detailImage}">
    </div>

    <div>
        <label>카테고리</label>
        <c:forEach var="category" items="${categories}">
            <label>
                <input type="checkbox" name="categoryIds" value="${category.categoryId}"
                <c:forEach var="selectedId" items="${selectedCategoryIds}">
                       <c:if test="${selectedId == category.categoryId}">checked</c:if>
                </c:forEach>
                >
                    ${category.categoryName}
            </label>
        </c:forEach>
    </div>

    <button type="submit">수정</button>
</form>