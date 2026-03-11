<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>

<%-- 헤더 부품 조립 --%>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<main>
    <div class="album py-5 bg-light">
        <div class="container" style="min-height: 600px;">
            <jsp:include page="${layout_content_holder}" />
        </div>
    </div>
</main>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />