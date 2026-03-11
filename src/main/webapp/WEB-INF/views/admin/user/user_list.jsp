<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h3 class="fw-bold">회원 관리</h3>
    <span class="badge bg-dark">총 회원 수: ${totalCount}명</span>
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
                    <td><fmt:formatNumber value="${u.userPoint}" pattern="#,###" /> P</td>
                    <td>
                        <fmt:parseDate value="${u.createdAt}" pattern="yyyy-MM-dd'T'HH:mm:ss" var="parsedDate" type="both" />
                        <fmt:formatDate value="${parsedDate}" pattern="yyyy-MM-dd" />
                    </td>
                    <td class="text-center">
                        <a href="/admin/user/modify.do?user_id=${u.userId}" class="btn btn-sm btn-outline-danger">
                            <i class="bi bi-pencil-square me-1"></i> 수정
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>

    <div class="card-footer bg-white py-3 border-0">
        <nav>
            <ul class="pagination justify-content-center mb-0">
                <c:forEach var="i" begin="1" end="${totalPage}">
                    <li class="page-item ${currentPage == i ? 'active' : ''}">
                        <a class="page-link" href="/admin/user/list.do?page=${i}">${i}</a>
                    </li>
                </c:forEach>
            </ul>
        </nav>
    </div>
</div>