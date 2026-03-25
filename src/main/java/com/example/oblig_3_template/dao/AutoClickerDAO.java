package com.example.oblig_3_template.dao;

import com.example.oblig_3_template.model.AutoClicker;

import java.util.List;
import java.util.Optional;

public interface AutoClickerDAO {

    List<AutoClicker> getAll();

    Optional<AutoClicker> getAutoClicker(int theId);

    int save(AutoClicker autoClicker);

    int update(int id,AutoClicker autoClicker);

    void remove(int TheId);
}
