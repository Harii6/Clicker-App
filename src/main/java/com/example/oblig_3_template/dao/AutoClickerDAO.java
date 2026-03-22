package com.example.oblig_3_template.dao;

import com.example.oblig_3_template.model.AutoClicker;

import java.util.List;

public interface AutoClickerDAO {

    List<AutoClicker> getAll();

    AutoClicker getAutoClicker(int theId);

    AutoClicker save(AutoClicker autoClicker);

    AutoClicker update(AutoClicker autoClicker);

    void remove(int TheId);
}
