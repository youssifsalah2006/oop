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
import java.util.Scanner;
public class JavaApplication34 {

    /**
     * @param args the command line arguments
     */
  

   public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of movies: ");
        int n = input.nextInt();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {

            input.nextLine();

            System.out.println("\nMovie " + (i + 1));

            System.out.print("Enter movie title: ");
            String title = input.nextLine();

            System.out.print("Enter director: ");
            String director = input.nextLine();

            System.out.print("Enter rating: ");
            double rating = input.nextDouble();

            movies[i] = new Movie(title, director, rating);
        }
        if (n > 0) {
            movies[0].updateRating(9.0);
        }

        System.out.println("\nMovies Information:");

        for (int i = 0; i < n; i++) {

            System.out.println("\nMovie " + (i + 1));

            System.out.println("Title: " +
                    movies[i].getMovieTitle());

            System.out.println("Director: " +
                    movies[i].getDirector());

            System.out.println("Rating: " +
                    movies[i].getRating());

            System.out.println("Recommended: " +
                    movies[i].isRecommended());
        }
    }
}

