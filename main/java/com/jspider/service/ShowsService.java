package com.jspider.service;


import com.jspider.dto.ShowDto;
public interface ShowsService {
    void addShow(Long audiId, Long movieId, ShowDto showDto);
}
