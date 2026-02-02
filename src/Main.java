import java.util.ArrayList;
import java.util.Arrays;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> books1 = new ArrayList<>(Arrays.asList("1984","Emma","Atomic Habits"));
        ArrayList<String> books2 = new ArrayList<>(Arrays.asList("Atomic Habits", "Dune", "Dracula"));
        ArrayList<String> merger = new ArrayList<>(books1);
        for(String book : books2){
            if(!merger.contains(book)){
                merger.add(book);
            }
        }
        System.out.println(merger);

        ArrayList<String> movies = new ArrayList<>(Arrays.asList("Spider Man","Batman","Superman", "Avengers"));
        String longestMovie = "";
        for(String movie : movies){
            if(movie.length() > longestMovie.length()){
                longestMovie = movie;
            }
        }
        System.out.println(longestMovie);

        ArrayList<String> food = new ArrayList<>(Arrays.asList("Pizza","Plov","Burger", "Pizza"));
        int pizzaCount = Collections.frequency(food, "Pizza");
        System.out.println(pizzaCount);

        ArrayList<String> fruits = new ArrayList<>(Arrays.asList("Banana", "Apple", "Banana", "Ananas", "Banana"));
        if(fruits.contains("Banana")){
            fruits.removeAll(Collections.singleton("Banana"));
        }
        System.out.println(fruits);
    }
}
