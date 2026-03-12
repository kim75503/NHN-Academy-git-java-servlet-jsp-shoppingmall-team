<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container py-4">

    <div class="p-4 p-md-5 mb-4 rounded-3 bg-light border">
        <div class="row align-items-center">
            <div class="col-lg-8">
                <h1 class="display-6 fw-bold mb-2">카테고리 관리</h1>
                <p class="lead mb-0 text-muted">
                    카테고리를 등록, 수정, 삭제하고 정렬 순서를 관리할 수 있습니다.
                </p>
            </div>
            <div class="col-lg-4 text-lg-end mt-3 mt-lg-0">
                <a href="${pageContext.request.contextPath}/admin/category/register.do"
                   class="btn btn-dark">
                    카테고리 등록
                </a>
            </div>
        </div>
    </div>

    <div class="card shadow-sm border-0">
        <div class="card-body">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h2 class="h4 mb-0">카테고리 목록</h2>
                <small class="text-muted">총 ${categoryPage.totalCount}개</small>
            </div>

            <c:choose>
                <c:when test="${not empty categoryPage.content}">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead class="table-light">
                            <tr>
                                <th>ID</th>
                                <th>카테고리명</th>
                                <th>정렬순서</th>
                                <th class="text-center">관리</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach var="category" items="${categoryPage.content}">
                                <tr>
                                    <td>${category.categoryId}</td>
                                    <td class="fw-semibold">${category.categoryName}</td>
                                    <td>${category.sortOrder}</td>
                                    <td class="text-center">
                                        <a href="${pageContext.request.contextPath}/admin/category/update.do?categoryId=${category.categoryId}"
                                           class="btn btn-sm btn-outline-secondary me-1">
                                            수정
                                        </a>

                                        <form method="post"
                                              action="${pageContext.request.contextPath}/admin/category/deleteAction.do"
                                              style="display:inline;">
                                            <input type="hidden" name="categoryId" value="${category.categoryId}">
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

                    <c:if test="${totalPage > 1}">
                        <div class="d-flex justify-content-center mt-4">
                            <nav>
                                <ul class="pagination mb-0">
                                    <c:if test="${currentPage > 1}">
                                        <li class="page-item">
                                            <a class="page-link"
                                               href="${pageContext.request.contextPath}/admin/category/list.do?page=${currentPage - 1}">
                                                이전
                                            </a>
                                        </li>
                                    </c:if>

                                    <c:forEach begin="1" end="${totalPage}" var="i">
                                        <li class="page-item ${i == currentPage ? 'active' : ''}">
                                            <a class="page-link"
                                               href="${pageContext.request.contextPath}/admin/category/list.do?page=${i}">
                                                    ${i}
                                            </a>
                                        </li>
                                    </c:forEach>

                                    <c:if test="${currentPage < totalPage}">
                                        <li class="page-item">
                                            <a class="page-link"
                                               href="${pageContext.request.contextPath}/admin/category/list.do?page=${currentPage + 1}">
                                                다음
                                            </a>
                                        </li>
                                    </c:if>
                                </ul>
                            </nav>
                        </div>
                    </c:if>
                </c:when>

                <c:otherwise>
                    <div class="text-center py-5">
                        <h3 class="h5 mb-2">등록된 카테고리가 없습니다.</h3>
                        <p class="text-muted mb-3">먼저 카테고리를 등록해 주세요.</p>
                        <a href="${pageContext.request.contextPath}/admin/category/register.do"
                           class="btn btn-dark">
                            카테고리 등록하기
                        </a>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

</div>