<%-- /WEB-INF/views/shop/mypage/point_history.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h3 class="fw-bold">포인트 이용 내역</h3>
    <div class="bg-light p-3 rounded-3 border">
        <span class="text-muted me-2">현재 사용 가능 포인트:</span>
        <span class="fs-4 fw-bold text-primary">
            <fmt:formatNumber value="${sessionScope.user.userPoint}" pattern="#,###" /> P
        </span>
    </div>
</div>

<div class="card shadow-sm border-0">
    <div class="table-responsive">
        <table class="table table-hover align-middle mb-0">
            <thead class="table-light">
            <tr>
                <th class="ps-4" style="width: 20%">일시</th>
                <th style="width: 55%">내용</th>
                <th class="text-end pe-4" style="width: 25%">포인트 변동</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="history" items="${histories}">
                <tr>
                    <td class="ps-4">
                        <small class="text-muted">
                            <fmt:parseDate value="${history.createdAt}" pattern="yyyy-MM-dd'T'HH:mm:ss" var="parsedDate" type="both" />
                            <fmt:formatDate value="${parsedDate}" pattern="yyyy-MM-dd HH:mm" />
                        </small>
                    </td>
                    <td>
                        <span class="fw-normal text-dark">${history.description}</span>
                    </td>
                    <td class="text-end pe-4">
                        <c:choose>
                            <c:when test="${history.amount > 0}">
                                <span class="fw-bold text-primary">
                                    +<fmt:formatNumber value="${history.amount}" pattern="#,###"/> P
                                </span>
                            </c:when>
                            <c:otherwise>
                                <span class="fw-bold text-danger">
                                    <fmt:formatNumber value="${history.amount}" pattern="#,###"/> P
                                </span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>

            <c:if test="${empty histories}">
                <tr>
                    <td colspan="3" class="text-center py-5">
                        <div class="text-muted">
                            <i class="bi bi-info-circle fs-2 d-block mb-2"></i>
                            포인트 이용 내역이 존재하지 않습니다.
                        </div>
                    </td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>

    <c:if test="${not empty histories}">
        <div class="card-footer bg-white py-3 border-0">
            <nav aria-label="Page navigation">
                <ul class="pagination justify-content-center mb-0">

                        <%-- 이전 페이지 버튼 --%>
                    <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                        <a class="page-item page-link" href="/mypage/point-history.do?page=${currentPage - 1}">이전</a>
                    </li>

                        <%-- 페이지 번호 반복 (1부터 totalPage까지) --%>
                    <c:forEach var="i" begin="1" end="${totalPage}">
                        <li class="page-item ${currentPage == i ? 'active' : ''}">
                            <a class="page-link" href="/mypage/point-history.do?page=${i}">${i}</a>
                        </li>
                    </c:forEach>

                        <%-- 다음 페이지 버튼 --%>
                    <li class="page-item ${currentPage == totalPage ? 'disabled' : ''}">
                        <a class="page-item page-link" href="/mypage/point-history.do?page=${currentPage + 1}">다음</a>
                    </li>

                </ul>
            </nav>
        </div>
    </c:if>
</div>