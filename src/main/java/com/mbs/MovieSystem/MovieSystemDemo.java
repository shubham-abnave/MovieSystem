package com.mbs.MovieSystem;

import java.util.ArrayList;
import java.util.List;

public class MovieSystemDemo {
    public static void main(String[] args) {
        MovieManager manager = new MovieManager();

        Movie m1 = new Movie(1, "Inception", "Sci-Fi", "Christopher Nolan");
        Movie m2 = new Movie(2, "Interstellar", "Sci-Fi", "Christopher Nolan");
        Movie m3 = new Movie(3, "The Dark Knight", "Action", "Christopher Nolan");
        Movie m4 = new Movie(4, "Spirited Away", "Animation", "Hayao Miyazaki");

        m1.setRating(8.8);
        m2.setRating(8.6);
        m3.setRating(9.0);
        m4.setRating(8.5);

        manager.addMovie(m1);
        manager.addMovie(m2);
        manager.addMovie(m3);
        manager.addMovie(m4);

        System.out.println("Count Sci-Fi: " + manager.countMovieByGenre("Sci-Fi"));
        System.out.println("Count Action: " + manager.countMovieByGenre("Action"));
        System.out.println("Avg Sci-Fi rating: " + manager.averageRatingByGenre("Sci-Fi"));
        System.out.println("Avg Animation rating: " + manager.averageRatingByGenre("Animation"));

        List<RatingUpdate> updates = new ArrayList<>();
        updates.add(new RatingUpdate(1, 9.1));
        updates.add(new RatingUpdate(2, 9.0));
        updates.add(new RatingUpdate(3, 9.2));
        updates.add(new RatingUpdate(4, 8.9));

        for (int i = 0; i < 10; i++) {
            updates.add(new RatingUpdate(1, 9.0 + (i % 3) * 0.01));
        }

        manager.updateRatingConcurrently(updates);

        System.out.println("Updated rating m1: " + manager.getMovieById(1).getRating());
        System.out.println("Updated rating m2: " + manager.getMovieById(2).getRating());
        System.out.println("Updated rating m3: " + manager.getMovieById(3).getRating());
        System.out.println("Updated rating m4: " + manager.getMovieById(4).getRating());

        System.out.println("New Avg Sci-Fi rating: " + manager.averageRatingByGenre("Sci-Fi"));
        System.out.println("New Avg Action rating: " + manager.averageRatingByGenre("Action"));
        System.out.println("New Avg Animation rating: " + manager.averageRatingByGenre("Animation"));
    }
}
