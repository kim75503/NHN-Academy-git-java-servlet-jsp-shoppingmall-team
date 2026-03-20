package com.nhnacademy.shoppingmall.controller.userAddress;

import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.domain.UserAddress;
import com.nhnacademy.shoppingmall.user.service.UserAddressService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/mypage/address")
@RequiredArgsConstructor
public class UserAddressController {

    private final UserAddressService addressService;

    @GetMapping("/list.do")
    public String list(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.do";
        }

        List<UserAddress> addresses = addressService.getUserAddresses(user.getUserId());
        model.addAttribute("addresses", addresses);

        return "shop/mypage/address_list";
    }

    @PostMapping("/registerAction.do")
    public String register(HttpSession session,
                           @RequestParam("address_detail") String detail) {
        User user = (User) session.getAttribute("user");

        if (user != null && detail != null && !detail.trim().isEmpty()) {
            UserAddress addr = UserAddress.builder()
                    .userId(user.getUserId())
                    .addressDetail(detail)
                    .build();
            addressService.registerAddress(addr);
        }

        return "redirect:/mypage/address/list.do";
    }

    @PostMapping("/updateAction.do")
    public String modify(HttpSession session,
                         @RequestParam("address_id") Long addressId,
                         @RequestParam("address_detail") String detail) {
        User user = (User) session.getAttribute("user");

        if (user != null && detail != null && !detail.trim().isEmpty()) {
            UserAddress addr = UserAddress.builder()
                    .addressId(addressId)
                    .userId(user.getUserId())
                    .addressDetail(detail)
                    .build();
            addressService.modifyAddress(addr);
        }

        return "redirect:/mypage/address/list.do";
    }

    @PostMapping("/deleteAction.do")
    public String delete(HttpSession session,
                         @RequestParam("address_id") Long addressId) {
        User user = (User) session.getAttribute("user");

        if (user != null) {
            addressService.removeAddress(addressId);
        }

        return "redirect:/mypage/address/list.do";
    }
}