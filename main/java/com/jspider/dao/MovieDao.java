package com.jspider.dao;

import com.jspider.entity.MovieEntity;
import com.jspider.enums.MovieStatus;


import java.util.List;

public interface MovieDao {
    void addMovie(MovieEntity movieEntity);
    List<MovieEntity> getMovieByStatus(MovieStatus status);
    MovieEntity getMovieByTitle(String title);
}
