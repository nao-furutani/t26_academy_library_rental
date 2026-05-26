package jp.co.metateam.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import jp.co.metateam.library.model.RentalManageDto;
import jp.co.metateam.library.service.AccountService;
import jp.co.metateam.library.service.RentalManageService;
import jp.co.metateam.library.service.StockService;
import jp.co.metateam.library.values.RentalStatus;
import lombok.extern.log4j.Log4j2;

/**
 * 貸出管理関連クラスß
 */
@Log4j2
@Controller
public class RentalManageController {

    /**
     * 貸出一覧画面初期表示
     * @param model
     * @return
     */

    private final AccountService accountService;
    private final StockService stockService;
    private final RentalManageService rentalManageService;

    @Autowired
    public RentalManageController(
            AccountService accountService,
            StockService stockService,
            RentalManageService rentalManageService) {

        this.accountService = accountService;
        this.stockService = stockService;
        this.rentalManageService = rentalManageService;
    }

    @GetMapping("/rental/index")
    public String index(Model model) {
        return "rental/index";
    }

    /**
     * 貸出追加画面
     */
    @GetMapping("/rental/add")
    public String add(Model model) {

        model.addAttribute("rentalManageDto", new RentalManageDto());
        model.addAttribute("title", "貸出登録");
        model.addAttribute("accounts", accountService.findAll());
        model.addAttribute("stockList", stockService.findAll());
        model.addAttribute("rentalStatus", RentalStatus.values());
        return "rental/add";
    }

    @PostMapping("/rental/add")
    public String register(@Valid @ModelAttribute RentalManageDto rentalManageDto, BindingResult result, Model model) {
        log.info("=== register開始 ===");
        try {
            if (result.hasErrors()) {
                log.info("=== バリデーションエラー ===");
                log.info(result.getAllErrors().toString());
                model.addAttribute("title", "貸出登録");
                model.addAttribute("accounts", accountService.findAll());
                model.addAttribute("stockList", stockService.findAll());
                model.addAttribute("rentalStatus", RentalStatus.values());
                return "rental/add";
            }

            this.rentalManageService.save(rentalManageDto);
            return "redirect:/rental/index";

        } catch (Exception e) {
            log.error("=== エラー発生 ===");
            log.error(e.getMessage());
            model.addAttribute("title", "貸出登録");
            model.addAttribute("accounts", accountService.findAll());
            model.addAttribute("stockList", stockService.findAll());
            model.addAttribute("rentalStatus", RentalStatus.values());
            return "rental/add";
        }
    }
}