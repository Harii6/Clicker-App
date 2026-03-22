package com.example.oblig_3_template.dao;


import com.example.oblig_3_template.model.Upgrade;

import java.util.List;

public interface UpgradeDAO {

    List<Upgrade> getAll();

    Upgrade getUpgrade(int theId);

    Upgrade save(Upgrade upgrade);

    Upgrade update(Upgrade upgrade);

    void remove(int TheId);
}
