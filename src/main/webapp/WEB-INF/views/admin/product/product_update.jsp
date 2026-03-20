<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="section1" value="${null}" />
<c:set var="section2" value="${null}" />
<c:set var="section3" value="${null}" />

<c:forEach var="section" items="${detailSections}">
    <c:if test="${section.sectionOrder == 1}">
        <c:set var="section1" value="${section}" />
    </c:if>
    <c:if test="${section.sectionOrder == 2}">
        <c:set var="section2" value="${section}" />
    </c:if>
    <c:if test="${section.sectionOrder == 3}">
        <c:set var="section3" value="${section}" />
    </c:if>
</c:forEach>
<div class="container py-4">

    <div class="p-4 p-md-5 mb-4 rounded-3 bg-light border">
        <h1 class="display-6 fw-bold mb-2">상품 수정</h1>
        <p class="lead mb-0 text-muted">
            상품 정보와 카테고리, 이미지를 수정합니다.
        </p>
    </div>

    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="card shadow-sm border-0">
                <div class="card-body p-4">
                    <form method="post"
                          action="${pageContext.request.contextPath}/admin/product/updateAction.do"
                          enctype="multipart/form-data">

                        <input type="hidden" name="productId" value="${product.productId}">
                        <input type="hidden" name="existingThumbImage" value="${product.thumbImage}">
                        <input type="hidden" name="existingThumbImageType" value="${product.thumbImageType}">
                        <input type="hidden" name="existingDetailImage" value="${product.detailImage}">
                        <input type="hidden" name="existingDetailImageType" value="${product.detailImageType}">

                        <input type="hidden" name="existingDescriptionImage1" value="${section1.descriptionImage}">
                        <input type="hidden" name="existingDescriptionImageType1" value="${section1.descriptionImageType}">
                        <input type="hidden" name="existingDescriptionImage2" value="${section2.descriptionImage}">
                        <input type="hidden" name="existingDescriptionImageType2" value="${section2.descriptionImageType}">
                        <input type="hidden" name="existingDescriptionImage3" value="${section3.descriptionImage}">
                        <input type="hidden" name="existingDescriptionImageType3" value="${section3.descriptionImageType}">

                        <div class="mb-3">
                            <label for="productName" class="form-label">상품명</label>
                            <input type="text"
                                   class="form-control"
                                   id="productName"
                                   name="productName"
                                   value="${product.productName}"
                                   required>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="productPrice" class="form-label">가격</label>
                                <input type="number"
                                       class="form-control"
                                       id="productPrice"
                                       name="productPrice"
                                       value="${product.productPrice}"
                                       required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label for="productStock" class="form-label">재고</label>
                                <input type="number"
                                       class="form-control"
                                       id="productStock"
                                       name="productStock"
                                       value="${product.productStock}"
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
                                                       id="category-${category.categoryId}"
                                                <c:forEach var="selectedId" items="${selectedCategoryIds}">
                                                       <c:if test="${selectedId == category.categoryId}">checked</c:if>
                                                </c:forEach>>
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
                        <hr class="my-4">

                        <div class="card border-0 shadow-sm mb-4">
                            <div class="card-body">
                                <h5 class="fw-bold mb-3">상단 설명</h5>
                                <div class="mb-3">
                                    <label class="form-label">섹션 이름</label>
                                    <input type="text"
                                           class="form-control"
                                           name="sectionName1"
                                           value="${section1.sectionName}">
                                </div>
                                <div class="mb-3">
                                    <label class="form-label">설명</label>
                                    <textarea class="form-control"
                                              name="description1"
                                              rows="4">${section1.description}</textarea>
                                </div>
                                <div>
                                    <label class="form-label">이미지</label>
                                    <input type="file" class="form-control" name="descriptionImage1">
                                </div>

                                <c:if test="${not empty section1.descriptionImage}">
                                    <div class="mt-3">
                                        <small class="text-muted d-block mb-2">현재 상단 이미지</small>
                                        <img src="data:${section1.descriptionImageType};base64,${section1.descriptionImage}"
                                             alt="상단 설명 이미지"
                                             class="rounded border"
                                             style="width:140px; height:140px; object-fit:cover;">
                                    </div>
                                </c:if>
                            </div>
                        </div>

                        <!-- 중단 설명 -->
                        <div class="card border-0 shadow-sm mb-4">
                            <div class="card-body">
                                <h5 class="fw-bold mb-3">중단 설명</h5>
                                <div class="mb-3">
                                    <label class="form-label">섹션 이름</label>
                                    <input type="text"
                                           class="form-control"
                                           name="sectionName2"
                                           value="${section2.sectionName}">
                                </div>
                                <div class="mb-3">
                                    <label class="form-label">설명</label>
                                    <textarea class="form-control"
                                              name="description2"
                                              rows="4">${section2.description}</textarea>
                                </div>
                                <div>
                                    <label class="form-label">이미지</label>
                                    <input type="file" class="form-control" name="descriptionImage2">
                                </div>

                                <c:if test="${not empty section2.descriptionImage}">
                                    <div class="mt-3">
                                        <small class="text-muted d-block mb-2">현재 중단 이미지</small>
                                        <img src="data:${section2.descriptionImageType};base64,${section2.descriptionImage}"
                                             alt="중단 설명 이미지"
                                             class="rounded border"
                                             style="width:140px; height:140px; object-fit:cover;">
                                    </div>
                                </c:if>
                            </div>
                        </div>

                        <!-- 하단 설명 -->
                        <div class="card border-0 shadow-sm mb-4">
                            <div class="card-body">
                                <h5 class="fw-bold mb-3">하단 설명</h5>
                                <div class="mb-3">
                                    <label class="form-label">섹션 이름</label>
                                    <input type="text"
                                           class="form-control"
                                           name="sectionName3"
                                           value="${section3.sectionName}">
                                </div>
                                <div class="mb-3">
                                    <label class="form-label">설명</label>
                                    <textarea class="form-control"
                                              name="description3"
                                              rows="4">${section3.description}</textarea>
                                </div>
                                <div>
                                    <label class="form-label">이미지</label>
                                    <input type="file" class="form-control" name="descriptionImage3">
                                </div>

                                <c:if test="${not empty section3.descriptionImage}">
                                    <div class="mt-3">
                                        <small class="text-muted d-block mb-2">현재 하단 이미지</small>
                                        <img src="data:${section3.descriptionImageType};base64,${section3.descriptionImage}"
                                             alt="하단 설명 이미지"
                                             class="rounded border"
                                             style="width:140px; height:140px; object-fit:cover;">
                                    </div>
                                </c:if>
                            </div>
                        </div>


                        <div class="mb-3">
                            <label for="thumbImageFile" class="form-label">썸네일 이미지</label>
                            <input type="file"
                                   class="form-control"
                                   id="thumbImageFile"
                                   name="thumbImageFile">

                            <c:if test="${not empty product.thumbImage}">
                                <div class="mt-2">
                                    <small class="text-muted d-block mb-2">현재 썸네일</small>
                                    <img src="data:${product.thumbImageType};base64,${product.thumbImage}"
                                         alt="thumb"
                                         style="width:120px; height:120px; object-fit:cover;"
                                         class="rounded border">
                                </div>
                            </c:if>
                        </div>

                        <div class="mb-4">
                            <label for="detailImageFile" class="form-label">상세 이미지</label>
                            <input type="file"
                                   class="form-control"
                                   id="detailImageFile"
                                   name="detailImageFile">

                            <c:if test="${not empty product.detailImage}">
                                <div class="mt-2">
                                    <small class="text-muted d-block mb-2">현재 상세 이미지</small>
                                    <img src="data:${product.detailImageType};base64,${product.detailImage}"
                                         alt="detail"
                                         style="width:120px; height:120px; object-fit:cover;"
                                         class="rounded border">
                                </div>
                            </c:if>
                        </div>

                        <div class="d-flex gap-2 justify-content-end">
                            <a href="${pageContext.request.contextPath}/admin/product/list.do"
                               class="btn btn-outline-secondary">
                                목록으로
                            </a>
                            <button type="submit" class="btn btn-dark">
                                수정하기
                            </button>
                        </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

</div>