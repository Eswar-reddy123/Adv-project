package com.jspider.dao;

import com.jspider.entity.ShowEntity;

public interface ShowDao {
    void addShow(ShowEntity showEntity);
    ShowEntity getShow(Long audiId);
    void updateShow(Long audiId);
    void deleteShow(Long audiId);
}

