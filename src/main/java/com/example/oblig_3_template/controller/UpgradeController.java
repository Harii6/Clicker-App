package com.example.oblig_3_template.controller;

import com.example.oblig_3_template.dao.UpgradeDAO;
import com.example.oblig_3_template.model.AutoClicker;
import com.example.oblig_3_template.model.Upgrade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/upgrades")
public class UpgradeController {

    UpgradeDAO upgradeDAO;

    public UpgradeController(UpgradeDAO upgradeDAO){this.upgradeDAO = upgradeDAO;}

    //TODO: full CRUD and Repository
    @GetMapping
    public List<Upgrade> getAll() {

        return upgradeDAO.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Upgrade> getOne(@PathVariable int id){

        Optional<Upgrade> temp = upgradeDAO.getUpgrade(id);

        return temp;
    }

    @PostMapping
    public int create(@RequestBody Upgrade upgrade){
        return upgradeDAO.save(upgrade);
    }

    @PutMapping("/{id}")
    public int update(@PathVariable int id,@RequestBody Upgrade upgrade){
        return  upgradeDAO.update(id,upgrade);

    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable int id){

        upgradeDAO.remove(id);
    }

}