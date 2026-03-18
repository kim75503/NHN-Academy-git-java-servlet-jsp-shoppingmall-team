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
//@RequestMapping(method = RequestMapping.Method.POST, value = "/mypage/address/deleteAction.do") // JSP와 주소 일치
//public class AddressDeleteController implements BaseController {
//    private final UserAddressService addressService = new UserAddressServiceImpl(new UserAddressRepositoryImpl());
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        User user = (User) req.getSession().getAttribute("user");
//
//        String addressIdRaw = req.getParameter("address_id");
//
//        if (user != null && addressIdRaw != null) {
//            Long addressId = Long.parseLong(addressIdRaw);
//            addressService.removeAddress(addressId);
//        }
//
//        return "redirect:/mypage/address.do";
//    }
//}
