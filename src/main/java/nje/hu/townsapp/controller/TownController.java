package nje.hu.townsapp.controller;

import nje.hu.townsapp.repository.TownRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TownController {

    private final TownRepository townRepository;

    public TownController(TownRepository townRepository) {
        this.townRepository = townRepository;
    }

    @GetMapping("/towns")
    public String listTowns(Model model) {
        model.addAttribute("towns", townRepository.findAll());
        return "towns";
    }
}
