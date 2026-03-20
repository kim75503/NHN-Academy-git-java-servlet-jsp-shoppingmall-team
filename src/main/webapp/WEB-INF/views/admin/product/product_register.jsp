<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container py-4">

  <div class="p-4 p-md-5 mb-4 rounded-3 bg-light border">
    <h1 class="display-6 fw-bold mb-2">상품 등록</h1>
    <p class="lead mb-0 text-muted">
      상품 정보, 카테고리, 이미지를 등록합니다.
    </p>
  </div>

  <div class="row justify-content-center">
    <div class="col-lg-8">
      <div class="card shadow-sm border-0">
        <div class="card-body p-4">
          <form method="post"
                action="${pageContext.request.contextPath}/admin/product/registerAction.do"
                enctype="multipart/form-data">

            <div class="mb-3">
              <label for="productName" class="form-label">상품명</label>
              <input type="text"
                     class="form-control"
                     id="productName"
                     name="productName"
                     required>
            </div>

            <div class="row">
              <div class="col-md-6 mb-3">
                <label for="productPrice" class="form-label">가격</label>
                <input type="number"
                       class="form-control"
                       id="productPrice"
                       name="productPrice"
                       required>
              </div>
              <div class="col-md-6 mb-3">
                <label for="productStock" class="form-label">재고</label>
                <input type="number"
                       class="form-control"
                       id="productStock"
                       name="productStock"
                       required>
              </div>
            </div>

            <div class="mb-3">
              <label class="form-label d-block">카테고리 선택</label>
              <div class="border rounded p-3 bg-light">
                <div class="row">
                  <c:forEach var="category" items="${categories}">
                    <div class="col-md-4 mb-2">
                      <div class="form-check">
                        <input class="form-check-input"
                               type="checkbox"
                               name="categoryIds"
                               value="${category.categoryId}"
                               id="category-${category.categoryId}">
                        <label class="form-check-label" for="category-${category.categoryId}">
                            ${category.categoryName}
                        </label>
                      </div>
                    </div>
                  </c:forEach>
                </div>
                <small class="text-muted">최소 1개, 최대 3개까지 선택할 수 있습니다.</small>
              </div>
            </div>

            <div class="card border-0 shadow-sm mb-4">
              <div class="card-body">
                <h5 class="fw-bold mb-3">상단 설명</h5>
                <div class="mb-3">
                  <label class="form-label">섹션 이름</label>
                  <input type="text" class="form-control" name="sectionName1" value="상단 설명">
                </div>
                <div class="mb-3">
                  <label class="form-label">설명</label>
                  <textarea class="form-control" name="description1" rows="4"></textarea>
                </div>
                <div>
                  <label class="form-label">이미지</label>
                  <input type="file" class="form-control" name="descriptionImage1">
                </div>
              </div>
            </div>

            <div class="card border-0 shadow-sm mb-4">
              <div class="card-body">
                <h5 class="fw-bold mb-3">중단 설명</h5>
                <div class="mb-3">
                  <label class="form-label">섹션 이름</label>
                  <input type="text" class="form-control" name="sectionName2" value="중단 설명">
                </div>
                <div class="mb-3">
                  <label class="form-label">설명</label>
                  <textarea class="form-control" name="description2" rows="4"></textarea>
                </div>
                <div>
                  <label class="form-label">이미지</label>
                  <input type="file" class="form-control" name="descriptionImage2">
                </div>
              </div>
            </div>

            <div class="card border-0 shadow-sm mb-4">
              <div class="card-body">
                <h5 class="fw-bold mb-3">하단 설명</h5>
                <div class="mb-3">
                  <label class="form-label">섹션 이름</label>
                  <input type="text" class="form-control" name="sectionName3" value="하단 설명">
                </div>
                <div class="mb-3">
                  <label class="form-label">설명</label>
                  <textarea class="form-control" name="description3" rows="4"></textarea>
                </div>
                <div>
                  <label class="form-label">이미지</label>
                  <input type="file" class="form-control" name="descriptionImage3">
                </div>
              </div>
            </div>



            <div class="mb-3">
              <label for="thumbImageFile" class="form-label">썸네일 이미지</label>
              <input type="file"
                     class="form-control"
                     id="thumbImageFile"
                     name="thumbImageFile">
            </div>

            <div class="mb-4">
              <label for="detailImageFile" class="form-label">상세 이미지</label>
              <input type="file"
                     class="form-control"
                     id="detailImageFile"
                     name="detailImageFile">
            </div>

            <div class="d-flex gap-2 justify-content-end">
              <a href="${pageContext.request.contextPath}/admin/product/list.do"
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