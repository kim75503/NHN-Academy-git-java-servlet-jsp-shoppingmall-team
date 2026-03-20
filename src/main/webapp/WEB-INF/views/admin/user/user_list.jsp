<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h3 class="fw-bold">회원 관리</h3>
</div>

<%-- Auth 필터 + 검색 --%>
<div class="mb-4">
    <ul class="nav nav-pills justify-content-center mb-3">
        <li class="nav-item">
            <a class="nav-link ${currentAuth eq 'ALL' ? 'active' : ''}" href="?auth=ALL">전체</a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${currentAuth eq 'ROLE_USER' ? 'active' : ''}" href="?auth=ROLE_USER">일반 회원</a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${currentAuth eq 'ROLE_ADMIN' ? 'active' : ''}" href="?auth=ROLE_ADMIN">관리자</a>
        </li>
    </ul>

    <%-- 검색창 --%>
    <form method="get" action="" class="d-flex justify-content-center gap-2">
        <input type="hidden" name="auth" value="${currentAuth}">
        <input type="text" name="userId" value="${searchUserId}"
               class="form-control w-25" placeholder="아이디로 검색">
        <button type="submit" class="btn btn-dark">검색</button>
        <a href="?auth=${currentAuth}" class="btn btn-outline-secondary">초기화</a>
    </form>
</div>

<div class="card shadow-sm border-0">
    <div class="table-responsive">
        <table class="table table-hover align-middle mb-0">
            <thead class="table-dark">
            <tr>
                <th class="ps-3">아이디</th>
                <th>이름</th>
                <th>권한</th>
                <th>포인트</th>
                <th>가입일</th>
                <th class="text-center">관리</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="u" items="${userList}">
                <tr>
                    <td class="ps-3 fw-bold">${u.userId}</td>
                    <td>${u.userName}</td>
                    <td>
                        <span class="badge ${u.userAuth == 'ROLE_ADMIN' ? 'bg-danger' : 'bg-primary'}">
                                ${u.userAuth}
                        </span>
                    </td>
                    <td><fmt:formatNumber value="${u.userPoint}" pattern="#,###"/> P</td>
                    <td>
                        <fmt:parseDate value="${u.createdAt}" pattern="yyyy-MM-dd'T'HH:mm:ss" var="parsedDate" type="both"/>
                        <fmt:formatDate value="${parsedDate}" pattern="yyyy-MM-dd"/>
                    </td>
                    <td class="text-center">
                        <a href="/admin/user/modify.do?user_id=${u.userId}" class="btn btn-sm btn-outline-danger">
                            <i class="bi bi-pencil-square me-1"></i> 수정
                        </a>
                    </td>
                </tr>
            </c:forEach>

            <c:if test="${empty userList}">
                <tr>
                    <td colspan="6" class="text-center py-5 text-muted">검색 결과가 없습니다.</td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>

    <div class="card-footer bg-white py-3 border-0">
        <nav>
            <ul class="pagination justify-content-center mb-0">
                <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                    <a class="page-link" href="?page=${currentPage - 1}&auth=${currentAuth}&userId=${searchUserId}">이전</a>
                </li>

                <c:forEach var="i" begin="1" end="${totalPage}">
                    <li class="page-item ${currentPage == i ? 'active' : ''}">
                        <a class="page-link" href="?page=${i}&auth=${currentAuth}&userId=${searchUserId}">${i}</a>
                    </li>
                </c:forEach>

                <li class="page-item ${currentPage == totalPage ? 'disabled' : ''}">
                    <a class="page-link" href="?page=${currentPage + 1}&auth=${currentAuth}&userId=${searchUserId}">다음</a>
                </li>
            </ul>
        </nav>
    </div>
</div>