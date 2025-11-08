package com.mbs.MovieSystem;

public class RatingUpdate {
    private int movieId;
    private double newRating;

    public RatingUpdate(int movieId, double newRating){
        this.movieId = movieId;
        this.newRating = newRating;
    }

    public int getMovieId(){
        return movieId;
    }

    public double getNewRating(){
        return newRating;
    }
}
