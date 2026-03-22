package com.example.oblig_3_template.dao;


import com.example.oblig_3_template.model.AutoClicker;
import com.example.oblig_3_template.model.Upgrade;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UpgradeDAOImpl implements UpgradeDAO{

    EntityManager entityManager;

    public UpgradeDAOImpl(EntityManager entityManager){this.entityManager = entityManager;}


    @Override
    public List<Upgrade> getAll() {
        List<Upgrade> upgrades = entityManager.createQuery("SELECT u FROM Upgrade u",Upgrade.class).getResultList();
        return upgrades;
    }

    @Override
    public Upgrade getUpgrade(int theId) {
        Upgrade tempUpgrade = entityManager.find(Upgrade.class,theId);
        return tempUpgrade;
    }

    @Override
    public Upgrade save(Upgrade upgrade) {
        entityManager.persist(upgrade);
        return upgrade;
    }

    @Override
    public Upgrade update(Upgrade upgrade) {
        entityManager.merge(upgrade);
        return upgrade;
    }

    @Override
    public void remove(int TheId) {
        Upgrade tempUpgrade = entityManager.find(Upgrade.class,TheId);
        entityManager.remove(tempUpgrade);

    }
}
