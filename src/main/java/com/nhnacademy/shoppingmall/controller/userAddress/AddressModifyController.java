//package com.nhnacademy.shoppingmall.controller.userAddress;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.domain.UserAddress;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserAddressRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.service.UserAddressService;
//import com.nhnacademy.shoppingmall.user.service.impl.UserAddressServiceImpl;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@RequestMapping(method = RequestMapping.Method.POST, value = "/mypage/address/updateAction.do") // JSP와 주소 일치시킴
//public class AddressModifyController implements BaseController {
//    private final UserAddressService addressService = new UserAddressServiceImpl(new UserAddressRepositoryImpl());
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        User user = (User) req.getSession().getAttribute("user");
//
//        String addressIdRaw = req.getParameter("address_id");
//        String detail = req.getParameter("address_detail");
//
//        if (user != null && addressIdRaw != null && detail != null && !detail.trim().isEmpty()) {
//            UserAddress addr = UserAddress.builder()
//                    .addressId(Long.parseLong(addressIdRaw))
//                    .userId(user.getUserId())
//                    .addressDetail(detail)
//                    .build();
//            addressService.modifyAddress(addr);
//        }
//
//        return "redirect:/mypage/address.do";
//    }
//}