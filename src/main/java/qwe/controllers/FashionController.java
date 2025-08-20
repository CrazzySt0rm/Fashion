package qwe.controllers;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qwe.dto.FashionDTO;
import qwe.models.Fashion;
import qwe.services.FashionService;

import java.util.Optional;

@Controller
@AllArgsConstructor
@CrossOrigin(origins="http://localhost:8081")
public class FashionController {

    private final FashionService fashionService;

    @PostMapping("/fashion/create")
    public String postFashion(@RequestParam("url") String url, Model model) {
        FashionDTO fashionDTO = new FashionDTO();
        fashionDTO.setUrl(url);
        model.addAttribute(fashionService.createFashion(fashionDTO));
        return "redirect:/homeland";
    }
    @GetMapping("/fashion/search")
    public String getFashion(Model model, String url) {
        Optional<Fashion> result = fashionService.readFashion(url);
        if (result.isPresent()) {
            model.addAttribute("thl", result.get());
        } else {
            return "/error-page";
        }
        return "result-page";
    }

    @PutMapping("/fashion/update")
    public String updFashion(Model model, Fashion fashion) {
        model.addAttribute(fashionService.updateFashion(fashion));
        return "/homeland";
    }

    @DeleteMapping("/fashion/delete/{id}")
    public String delFashion(@PathVariable(value = "id") Long id) {
        fashionService.deleteFashion(id);
        return "/homeland";
    }

    @GetMapping("/homeland")
    public String getHL() {
        return "homeland";
    }
    @GetMapping("/login-page")
    public String getLP() {
        return "login-page";
    }

    @GetMapping("/result-page")
    public String getRP() {
        return "result-page";
    }
    @GetMapping("/error-page")
    public String getEP() {
        return "error-page";
    }
}
