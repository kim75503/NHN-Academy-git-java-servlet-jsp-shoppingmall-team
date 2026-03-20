<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- 동일한 헤더 사용 --%>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<main class="py-5 bg-light">
    <div class="container" style="min-height: 600px;">
        <div class="row">
            <div class="col-md-3">
                <div class="list-group shadow-sm">
                    <c:set var="currentPath" value="${requestScope['jakarta.servlet.forward.servlet_path']}" />
                    <a href="/mypage.do" class="list-group-item list-group-item-action ${currentPath == '/mypage.do' ? 'active' : ''}"><i class="bi bi-house-door me-2"></i>마이페이지 홈</a>
                    <a href="/mypage/address/list.do" class="list-group-item list-group-item-action ${currentPath.contains('address') ? 'active' : ''}">주소 관리</a>
                    <a href="/mypage/order-list.do" class="list-group-item list-group-item-action ${currentPath.contains('order') ? 'active' : ''}">주문 내역</a>
                    <a href="/mypage/point-history.do" class="list-group-item list-group-item-action ${currentPath.contains('point') ? 'active' : ''}">포인트 내역</a>
                </div>
            </div>

            <div class="col-md-9">
                <div class="p-4 bg-white border rounded shadow-sm">
                    <jsp:include page="${layout_content_holder}" />
                </div>
            </div>
        </div>
    </div>
</main>

<%-- 동일한 푸터 사용 --%>
<jsp:include page="/WEB-INF/views/layout/footer.jsp" />