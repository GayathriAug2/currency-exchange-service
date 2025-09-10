package com.udemy.microservices.currencyexchangeservice.controller;
import java.util.ArrayList;
import java.util.List;

public class Movie {
    private String name;
    private String genre;
    
    static List<Movie> movies = new ArrayList<>();

    // Default constructor
    public Movie() {
    }

    // Parameterized constructor
    public Movie(String name, String genre) {
        this.name = name;
        this.genre = genre;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for genre
    public String getGenre() {
        return genre;
    }

    // Setter for genre
    public void setGenre(String genre) {
        this.genre = genre;
    }

    // Method to return some dummy movie data
    public static List<Movie> getAllMovies() {
        movies.add(new Movie("The Shawshank Redemption", "Comedy"));
        movies.add(new Movie("The Dark Knight", "Horror"));
        movies.add(new Movie("Pulp Fiction", "Comedy"));
        movies.add(new Movie("Forrest Gump", "Comedy"));
        movies.add(new Movie("The Matrix", "Horror"));
        return movies;
    }

    @Override
    public String toString() {
        return "Movie{" +
               "name='" + name + '\'' +
               ", genre='" + genre + '\'' +
               '}';
    }
    public static List<Movie> AddMovie() {
        movies.add(new Movie("The Shawshank Redemption", "Comedy"));
        movies.add(new Movie("The Dark Knight", "Horror"));
        movies.add(new Movie("Pulp Fiction", "Comedy"));
        movies.add(new Movie("Forrest Gump", "Comedy"));
        movies.add(new Movie("The Matrix", "Horror"));
        return movies;
    }
}
