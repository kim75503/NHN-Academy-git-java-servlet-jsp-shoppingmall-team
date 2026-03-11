<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<div class="container py-4">

    <div class="p-4 p-md-5 mb-4 rounded-3 bg-light border">
        <h1 class="display-6 fw-bold mb-2">카테고리 등록</h1>
        <p class="lead mb-0 text-muted">
            새로운 카테고리를 추가하고 정렬 순서를 지정합니다.
        </p>
    </div>

    <div class="row justify-content-center">
        <div class="col-lg-7">
            <div class="card shadow-sm border-0">
                <div class="card-body p-4">
                    <form method="post"
                          action="${pageContext.request.contextPath}/admin/category/registerAction.do">

                        <div class="mb-3">
                            <label for="categoryName" class="form-label">카테고리명</label>
                            <input type="text"
                                   class="form-control"
                                   id="categoryName"
                                   name="categoryName"
                                   placeholder="예: 상의, 하의, 신발"
                                   required>
                        </div>

                        <div class="mb-4">
                            <label for="sortOrder" class="form-label">정렬순서</label>
                            <input type="number"
                                   class="form-control"
                                   id="sortOrder"
                                   name="sortOrder"
                                   placeholder="숫자가 작을수록 먼저 노출됩니다"
                                   required>
                        </div>

                        <div class="d-flex gap-2 justify-content-end">
                            <a href="${pageContext.request.contextPath}/admin/category/list.do"
                               class="btn btn-outline-secondary">
                                목록으로
                            </a>
                            <button type="submit" class="btn btn-dark">
                                등록하기
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

</div>