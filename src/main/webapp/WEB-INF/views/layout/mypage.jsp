<%-- WEB-INF/views/shop/mypage/mypage_layout.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="row">
    <div class="col-md-3">
        <div class="list-group">
            <c:set var="currentPath" value="${requestScope['jakarta.servlet.forward.servlet_path']}" />

            <a href="/mypage/address.do"
               class="list-group-item list-group-item-action ${currentPath == '/mypage/address.do' ? 'active' : ''}">
                주소 관리
            </a>
            <a href="/order/list.do"
               class="list-group-item list-group-item-action ${currentPath == '/order/list.do' ? 'active' : ''}">
                주문 내역
            </a>
            <a href="/point/history.do"
               class="list-group-item list-group-item-action ${currentPath == '/point/history.do' ? 'active' : ''}">
                포인트 내역
            </a>
        </div>
    </div>

    <div class="col-md-9">
        <jsp:include page="${mypage_view}" />
    </div>
</div>