package com.example.oblig_3_template.dao;


import com.example.oblig_3_template.model.AutoClicker;
import com.example.oblig_3_template.model.Upgrade;

import java.util.List;
import java.util.Optional;

public interface UpgradeDAO {

    List<Upgrade> getAll();

    Optional<Upgrade> getUpgrade(int theId);

    int save(Upgrade upgrade);

    int update(int theId,Upgrade upgrade);

    void remove(int TheId);
}
