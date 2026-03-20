package com.nhnacademy.shoppingmall.controller.admin.user;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.domain.User.Auth;
import com.nhnacademy.shoppingmall.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/admin/user")
@RequiredArgsConstructor
@Controller
public class AdminUserController {
    private final UserService userService;
    @GetMapping("/list.do")
    public String userList(Model model,
                           @RequestParam(value = "page", defaultValue = "1") int page,
                           @RequestParam(value = "auth", required = false) String authStr,
                           @RequestParam(value = "userId", required = false) String userId) {
        int pageSize = 10;

        Auth auth = (authStr == null || authStr.equals("ALL")) ? null : Auth.valueOf(authStr);

        Page<User> userPage = userService.getAllUsers(auth, userId, page, pageSize);

        long totalPage = (userPage.getTotalCount() + pageSize - 1) / pageSize;

        model.addAttribute("userList", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("currentAuth", authStr != null ? authStr : "ALL");
        model.addAttribute("searchUserId", userId != null ? userId : "");

        return "/admin/user/user_list";
    }
    @GetMapping("/modify.do")
    public String userModifyForm(Model model, @RequestParam("user_id") String id ) {
        User user = userService.getUser(id);
        model.addAttribute("targetUser", user);
        return "admin/user/user_modify";
    }

    @PostMapping("/update.do")
    public String userUpdate(@RequestParam("user_id") String id,
                             @RequestParam("user_name") String name,
                             @RequestParam("user_birth") String birth,
                             @RequestParam("user_point") Integer point,
                             @RequestParam("user_auth") String strAuth) {
        Auth auth = Auth.valueOf(strAuth);

        User user = userService.getUser(id);

        User updatedUser = new User(
                user.getUserId(), name, user.getUserPassword(), birth,
                auth, point, user.getCreatedAt(), user.getLatestLoginAt()
        );

        userService.updateUser(updatedUser);

        return "redirect:/admin/user/list.do";
    }
}
