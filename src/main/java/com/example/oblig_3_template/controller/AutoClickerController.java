package com.example.oblig_3_template.controller;

import com.example.oblig_3_template.dao.AutoClickerDAO;
import com.example.oblig_3_template.model.AutoClicker;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    @GetMapping("/{id}")
    public Optional<AutoClicker> getOne(@PathVariable int id){

        Optional<AutoClicker> temp = autoClickerDAO.getAutoClicker(id);

        return temp;
    }

    @PostMapping
    public int create(@RequestBody AutoClicker autoClicker){
        System.out.println("HIT CONTROLLER");
        return autoClickerDAO.save(autoClicker);
    }

    @PutMapping("/{id}")
    public int update(@PathVariable int id,@RequestBody AutoClicker autoClicker){
        return  autoClickerDAO.update(id,autoClicker);

    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable int id){

        autoClickerDAO.remove(id);
    }

}