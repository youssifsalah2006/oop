/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication34;

/**
 *
 * @author yossi
 */

public class Movie {

    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        movieTitle = "Unknown";
        director = "Unknown";
        rating = 0;
    }
    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void updateRating(double newRating) {
        rating = newRating;
    }
    public boolean isRecommended() {
        return rating >= 7.5;
    }
}

