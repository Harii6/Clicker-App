package com.example.oblig_3_template.dao;

import com.example.oblig_3_template.model.AutoClicker;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AutoClickerImpl implements AutoClickerDAO {

    EntityManager entityManager;

    public AutoClickerImpl(EntityManager entityManager){this.entityManager = entityManager;}

    @Override
    public List<AutoClicker> getAll() {
        List<AutoClicker> autoClickers =
                entityManager.createQuery("SELECT a FROM AutoClicker a",AutoClicker.class).getResultList();
        return autoClickers;
    }

    @Override
    public AutoClicker getAutoClicker(int theId) {
        AutoClicker tempAutoClicker = entityManager.find(AutoClicker.class,theId);
        return tempAutoClicker;
    }

    @Override
    public AutoClicker save(AutoClicker autoClicker) {
        entityManager.persist(autoClicker);
        return autoClicker;
    }

    @Override
    public AutoClicker update(AutoClicker autoClicker) {
        entityManager.merge(autoClicker);
        return autoClicker;
    }

    @Override
    public void remove(int TheId) {
        AutoClicker tempAutoClicker = entityManager.find(AutoClicker.class,TheId);
        entityManager.remove(tempAutoClicker);
    }
}
