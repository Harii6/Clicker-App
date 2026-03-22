package com.example.oblig_3_template.controller;

import com.example.oblig_3_template.dao.UpgradeDAO;
import com.example.oblig_3_template.model.Upgrade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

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

}