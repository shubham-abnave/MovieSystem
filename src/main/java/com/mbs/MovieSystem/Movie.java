package com.mbs.MovieSystem;

public class Movie {
    private int id;
    private String title;
    private String genre;
    private String director;
    private double rating;

    public Movie(int id, String title, String genre, String director){
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.director = director;
    }


    public int getId(){
        return this.id;
    }

    public String getGenre() {
        return this.genre;
    }

    public String getTitle(){
        return this.title;
    }

    public String getDirector(){
        return this.director;
    }

    public double getRating(){
        return this.rating;
    }

    public void setRating(double rating){
        this.rating = rating;
    }


}

