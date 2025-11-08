package com.mbs.MovieSystem;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MovieManager {

    private ConcurrentHashMap<Integer, Movie> movieMap = new ConcurrentHashMap<>();

    public void addMovie(Movie movie){
        movieMap.put(movie.getId(), movie);
    }


    public Movie getMovieById(int id){
        return movieMap.get(id);
    }

    public int countMovieByGenre(String genre){
        int count = 0;

        for(Movie movie : movieMap.values()){
            if(movie.getGenre().equalsIgnoreCase(genre)){
                count++;
            }
        }
        return count;
    }


    public double averageRatingByGenre(String genre){
        double sum = 0.0;
        int count = 0;

        for(Movie movie : movieMap.values()){
            if(movie.getGenre().equalsIgnoreCase(genre)){
                sum += movie.getRating();
                count++;
            }
        }

        return count == 0 ? 0.0 : sum / count;
    }


    public void updateRatingConcurrently(List<RatingUpdate> updates){
        if (updates == null || updates.isEmpty()) {
            return;
        }

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (RatingUpdate ratingUpdate : updates) {
            executor.submit(() -> {
                Movie movie = movieMap.get(ratingUpdate.getMovieId());
                if (movie != null) {
                    synchronized (movie) {
                        movie.setRating(ratingUpdate.getNewRating());
                    }
                }
            });
        }

        executor.shutdown();
        try {
            if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException ie) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }



}
