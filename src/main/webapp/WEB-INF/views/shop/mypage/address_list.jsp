<%-- /WEB-INF/views/shop/mypage/address_list.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h3 class="fw-bold">내 배송지 관리</h3>
    <button type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#registerAddressModal">
        <i class="bi bi-plus-lg"></i> 새 주소 등록
    </button>
</div>

<div class="card shadow-sm">
    <table class="table table-hover mb-0">
        <thead class="table-light">
        <tr>
            <th class="ps-4">배송지 주소</th>
            <th style="width: 160px;" class="text-center">관리</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="addr" items="${addresses}">
            <tr>
                <td class="align-middle ps-4">${addr.addressDetail}</td>
                <td class="align-middle text-center">
                    <div class="d-flex justify-content-center gap-2">
                        <button type="button" class="btn btn-sm btn-outline-primary"
                                data-bs-toggle="modal"
                                data-bs-target="#editAddressModal"
                                data-id="${addr.addressId}"
                                data-detail="${addr.addressDetail}">수정</button>

                        <form action="/mypage/address/deleteAction.do" method="post"
                              onsubmit="return confirm('이 주소를 삭제하시겠습니까?');" style="margin:0;">
                            <input type="hidden" name="address_id" value="${addr.addressId}">
                            <button type="submit" class="btn btn-sm btn-outline-danger">삭제</button>
                        </form>
                    </div>
                </td>
            </tr>
        </c:forEach>

        <%-- 목록이 비어있을 경우 --%>
        <c:if test="${empty addresses}">
            <tr>
                <td colspan="2" class="text-center py-5 text-muted">
                    등록된 배송지가 없습니다. 새로운 주소를 등록해 주세요.
                </td>
            </tr>
        </c:if>
        </tbody>
    </table>
</div>

<div class="modal fade" id="registerAddressModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="/mypage/address/registerAction.do" method="post">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold">새 배송지 등록</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label for="reg_address_detail" class="form-label">상세 주소</label>
                        <input type="text" class="form-control" name="address_detail" id="reg_address_detail"
                               placeholder="예) 서울특별시 강남구 테헤란로..." required>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">취소</button>
                    <button type="submit" class="btn btn-primary">등록하기</button>
                </div>
            </form>
        </div>
    </div>
</div>

<div class="modal fade" id="editAddressModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="/mypage/address/updateAction.do" method="post">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold">배송지 수정</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <input type="hidden" name="address_id" id="edit_address_id">
                    <div class="mb-3">
                        <label for="edit_address_detail" class="form-label">주소 수정</label>
                        <input type="text" class="form-control" name="address_detail" id="edit_address_detail" required>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">취소</button>
                    <button type="submit" class="btn btn-primary">수정 완료</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        const editModal = document.getElementById('editAddressModal');
        if (editModal) {
            editModal.addEventListener('show.bs.modal', function (event) {
                // 클릭된 버튼에서 데이터를 추출
                const button = event.relatedTarget;
                const id = button.getAttribute('data-id');
                const detail = button.getAttribute('data-detail');

                // 모달 내부 input에 값 세팅
                const idInput = editModal.querySelector('#edit_address_id');
                const detailInput = editModal.querySelector('#edit_address_detail');

                idInput.value = id;
                detailInput.value = detail;
            });
        }
    });
</script>