package com.example.oblig_3_template.controller;

import com.example.oblig_3_template.dao.AutoClickerDAO;
import com.example.oblig_3_template.model.AutoClicker;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/autoclickers")
public class AutoClickerController {

    AutoClickerDAO autoClickerDAO;

    public AutoClickerController(AutoClickerDAO autoClickerDAO){this.autoClickerDAO = autoClickerDAO;}

    //TODO: full CRUD and Repository
    @GetMapping
    public List<AutoClicker> getAll() {
        return autoClickerDAO.getAll();
    }

}