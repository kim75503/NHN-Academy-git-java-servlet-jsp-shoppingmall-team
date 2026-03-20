package com.nhnacademy.shoppingmall.controller.admin.product;

import com.nhnacademy.shoppingmall.category.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.controller.admin.product.section.ProductDetailSectionFactory;
import com.nhnacademy.shoppingmall.controller.admin.product.section.SectionForm;
import com.nhnacademy.shoppingmall.controller.admin.product.util.ImageData;
import com.nhnacademy.shoppingmall.controller.admin.product.util.ProductFile;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.domain.ProductDetailSection;
import com.nhnacademy.shoppingmall.product.service.ProductDetailSectionService;
import com.nhnacademy.shoppingmall.product.service.ProductService;

import com.nhnacademy.shoppingmall.product.service.impl.ProductDetailSectionServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/product")
public class AdminProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final ProductDetailSectionService productDetailSectionService;
    private final ProductDetailSectionFactory productDetailSectionFactory;

    @PostMapping("/deleteAction.do")
    public String deleteAction(@RequestParam("productId")int productId) {
        productService.deleteProduct(productId);
        return "redirect:/admin/product/list.do";
    }

    @GetMapping("/list.do")
    public String list(Model model, @RequestParam(value = "page", defaultValue = "1") int page) {

        int size = 10;

        Page<Product> productPage = productService.getProductPage(page, size);

        long totalCount = productPage.getTotalCount();
        int totalPage = (int) Math.ceil((double) totalCount / size);

        if (totalPage == 0) {
            totalPage = 1;
        }

        model.addAttribute("productPage", productPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);

        return "/admin/product/product_list";
    }

    @GetMapping("/register.do")
    public String register(Model model) {
        model.addAttribute("categories", categoryService.getCategories());
        return "/admin/product/product_register";
    }

    @PostMapping("/registerAction.do")
    public String registerAction(@RequestParam("productName")String productName,
                                 @RequestParam("productPrice")int productPrice,
                                 @RequestParam("productStock")int productStock,
                                 @RequestParam(value = "categoryIds", required = false) List<Integer> categoryIds,
                                 @RequestParam(value = "thumbImageFile", required = false) MultipartFile thumbImageFile,
                                 @RequestParam(value = "detailImageFile",required = false) MultipartFile detailImageFile,

                                 @RequestParam(value = "sectionName1", required = false) String sectionName1,
                                 @RequestParam(value = "description1", required = false) String description1,
                                 @RequestParam(value = "descriptionImage1", required = false) MultipartFile descriptionImage1,

                                 @RequestParam(value = "sectionName2", required = false) String sectionName2,
                                 @RequestParam(value = "description2", required = false) String description2,
                                 @RequestParam(value = "descriptionImage2", required = false) MultipartFile descriptionImage2,

                                 @RequestParam(value = "sectionName3", required = false) String sectionName3,
                                 @RequestParam(value = "description3", required = false) String description3,
                                 @RequestParam(value = "descriptionImage3", required = false) MultipartFile descriptionImage3) {
        try {
            ImageData thumbImageData = ProductFile.toBase64ImageData(thumbImageFile);
            ImageData detailImageData = ProductFile.toBase64ImageData(detailImageFile);

            String thumbImage = thumbImageData != null ? thumbImageData.getBase64Data() : null;
            String thumbImageType = thumbImageData != null ? thumbImageData.getMimeType() : null;

            String detailImage = detailImageData != null ? detailImageData.getBase64Data() : null;
            String detailImageType = detailImageData != null ? detailImageData.getMimeType() : null;

            if (categoryIds == null) {
                categoryIds = new ArrayList<>();
            }


            Product product = new Product(
                    0,
                    productName,
                    productPrice,
                    productStock,
                    thumbImage,
                    thumbImageType,
                    detailImage,
                    detailImageType
            );

            int productId = productService.saveProduct(product, categoryIds);

            List<SectionForm> sectionForms = List.of(
                    new SectionForm(1, sectionName1, description1, descriptionImage1, null, null),
                    new SectionForm(2, sectionName2, description2, descriptionImage2, null, null),
                    new SectionForm(3, sectionName3, description3, descriptionImage3, null, null)
            );

            List<ProductDetailSection> sections =
                    productDetailSectionFactory.buildSections(productId, sectionForms);

            productDetailSectionService.replaceSections(productId,sections);


            return "redirect:/admin/product/list.do";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/update.do")
    public String update(Model model, @RequestParam("productId")int productId) {
        model.addAttribute("product", productService.getProduct(productId));
        model.addAttribute("categories", categoryService.getCategories());
        model.addAttribute("selectedCategoryIds", productService.getCategoryIdsByProductId(productId));
        model.addAttribute("detailSections", productDetailSectionService.getSectionsByProductId(productId));
        return "/admin/product/product_update";
    }

    @PostMapping("/updateAction.do")
    public String updateAction(HttpSession session,
                               @RequestParam("productId") int productId,
                               @RequestParam("productName") String productName,
                               @RequestParam("productPrice") int productPrice,
                               @RequestParam("productStock") int productStock,
                               @RequestParam("existingThumbImage") String existingThumbImage,
                               @RequestParam("existingThumbImageType") String existingThumbImageType,
                               @RequestParam("existingDetailImage") String existingDetailImage,
                               @RequestParam("existingDetailImageType") String existingDetailImageType,
                               @RequestParam(value = "thumbImageFile", required = false) MultipartFile thumbImageFile,
                               @RequestParam(value = "detailImageFile", required = false) MultipartFile detailImageFile,
                               @RequestParam(value = "categoryIds", required = false) List<Integer> categoryIds,

                               @RequestParam(value = "sectionName1", required = false) String sectionName1,
                               @RequestParam(value = "description1", required = false) String description1,
                               @RequestParam(value = "descriptionImage1", required = false) MultipartFile descriptionImage1,

                               @RequestParam(value = "sectionName2", required = false) String sectionName2,
                               @RequestParam(value = "description2", required = false) String description2,
                               @RequestParam(value = "descriptionImage2", required = false) MultipartFile descriptionImage2,

                               @RequestParam(value = "sectionName3", required = false) String sectionName3,
                               @RequestParam(value = "description3", required = false) String description3,
                               @RequestParam(value = "descriptionImage3", required = false) MultipartFile descriptionImage3,

                               @RequestParam(value = "existingDescriptionImage1", required = false) String existingDescriptionImage1,
                               @RequestParam(value = "existingDescriptionImageType1", required = false) String existingDescriptionImageType1,

                               @RequestParam(value = "existingDescriptionImage2", required = false) String existingDescriptionImage2,
                               @RequestParam(value = "existingDescriptionImageType2", required = false) String existingDescriptionImageType2,

                               @RequestParam(value = "existingDescriptionImage3", required = false) String existingDescriptionImage3,
                               @RequestParam(value = "existingDescriptionImageType3", required = false) String existingDescriptionImageType3) {
        try {
            ImageData thumbImageData = ProductFile.toBase64ImageData(thumbImageFile);
            ImageData detailImageData = ProductFile.toBase64ImageData(detailImageFile);

            String thumbImage = thumbImageData != null ? thumbImageData.getBase64Data() : existingThumbImage;
            String thumbImageType = thumbImageData != null ? thumbImageData.getMimeType() : existingThumbImageType;

            String detailImage = detailImageData != null ? detailImageData.getBase64Data() : existingDetailImage;
            String detailImageType = detailImageData != null ? detailImageData.getMimeType() : existingDetailImageType;

            if (categoryIds == null) {
                categoryIds = new ArrayList<>();
            }

            Product product = new Product(
                    productId,
                    productName,
                    productPrice,
                    productStock,
                    thumbImage,
                    thumbImageType,
                    detailImage,
                    detailImageType
            );

            productService.updateProduct(product, categoryIds);

            List<SectionForm> sectionForms = List.of(
                    new SectionForm(1, sectionName1, description1, descriptionImage1, existingDescriptionImage1, existingDescriptionImageType1),
                    new SectionForm(2, sectionName2, description2, descriptionImage2, existingDescriptionImage2, existingDescriptionImageType2),
                    new SectionForm(3, sectionName3, description3, descriptionImage3, existingDescriptionImage3, existingDescriptionImageType3)
            );

            List<ProductDetailSection> sections =
                    productDetailSectionFactory.buildSections(productId, sectionForms);

            productDetailSectionService.replaceSections(productId, sections);

            return "redirect:/admin/product/list.do";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}