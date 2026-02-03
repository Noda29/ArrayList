import java.util.ArrayList;
import java.util.Arrays;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //1
        ArrayList<String> books1 = new ArrayList<>(Arrays.asList("1984","Emma","Atomic Habits"));
        ArrayList<String> books2 = new ArrayList<>(Arrays.asList("Atomic Habits", "Dune", "Dracula"));
        ArrayList<String> merger = new ArrayList<>(books1);
        for(String book : books2){
            if(!merger.contains(book)){
                merger.add(book);
            }
        }
        System.out.println(merger);

        //2
        ArrayList<String> movies = new ArrayList<>(Arrays.asList("Spider Man","Batman","Superman", "Avengers"));
        String longestMovie = "";
        for(String movie : movies){
            if(movie.length() > longestMovie.length()){
                longestMovie = movie;
            }
        }
        System.out.println(longestMovie);

        //3
        ArrayList<String> food = new ArrayList<>(Arrays.asList("Pizza","Plov","Burger", "Pizza"));
        int pizzaCount = Collections.frequency(food, "Pizza");
        System.out.println(pizzaCount);

        //4
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList("Banana", "Apple", "Banana", "Ananas", "Banana"));
        if(fruits.contains("Banana")){
            fruits.removeAll(Collections.singleton("Banana"));
        }
        System.out.println(fruits);

        //5
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Black", "White", "Blue", "Green", "Red"));
        for (int i = 0; i < colors.size(); i++) {
            colors.set(i, "Black");
        }
        System.out.println(colors);

        //6
        List<String> sports = new ArrayList<>(Arrays.asList("Cricket", "Football", "Basketball", "Tennis", "Hockey"));
        List<String> targetSports = Arrays.asList("Football", "Tennis");
        boolean containsAll = sports.containsAll(targetSports);
        System.out.println(containsAll);

        //7
        ArrayList<String> flowers = new ArrayList<>(Arrays.asList("Lily", "Rose", "Tulip", "Daisy", "Rose", "Orchid"));
        int firstIndex = flowers.indexOf("Rose");
        int lastIndex = flowers.lastIndexOf("Rose");
        System.out.println("First index: " + firstIndex);
        System.out.println("Last index: " + lastIndex);

        //8
        ArrayList<String> animals = new ArrayList<>(Arrays.asList("Dog", "Cat", "Dog", "Horse", "Cat"));
        ArrayList<String> unique = new ArrayList<>();
        for (String animal : animals) {
            if (!unique.contains(animal)) {
                unique.add(animal);
            }
        }
        animals = unique;
        System.out.println(animals);

        //9
        ArrayList<String> cities = new ArrayList<>(Arrays.asList("Bishkek", "Osh", "Moscow", "London", "Paris"));
        String[] cityArray = cities.toArray(new String[0]);
        System.out.println(Arrays.toString(cityArray));

        //10
        Integer[] numbers = {1, 2, 3};
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(numbers));
        System.out.println(list);

        //11
        ArrayList<String> countries1 = new ArrayList<>(Arrays.asList("Kyrgyzstan", "Russia", "USA", "China"));
        ArrayList<String> countries2 = new ArrayList<>(Arrays.asList("Kyrgyzstan", "Germany", "USA", "Iran"));
        ArrayList<String> common = new ArrayList<>();
        for (int i = 0; i<countries1.size(); i++) {
            String country1 = countries1.get(i);
            for (int j = 0; j < countries1.size(); j++) {
                String country2 = countries2.get(j);
                if (country1.equals(country2)) {
                    if (!common.contains(country1)) {
                        common.add(country1);
                    }
                    break;
                }
            }
        }
        System.out.println(common);

        //12
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Anna", "Bob", "Alice", "John"));

        Iterator<String> it = names.iterator();
        while (it.hasNext()) {
            String name = it.next();
            if (name.length() % 2 == 0) {
                it.remove();
            }
        }
        System.out.println(names);

        //13
        ArrayList<String> songs = new ArrayList<>(Arrays.asList("Bohemian Rhapsody", "Yesterday", "Stayin' Alive", "Halo", "Stan"));

        String shortest = songs.get(0);

        for (String song : songs) {
            if (song.length() < shortest.length()) {
                shortest = song;
            }
        }
        System.out.println(shortest);

        //14
        ArrayList<String> words = new ArrayList<>(Arrays.asList("Apple", "Banana", "Myaw", "Java", "Education"));

        System.out.println("Before: " + words);

        for (int i = 0; i < words.size(); i++) {
            String original = words.get(i);
            String modified = original.replaceAll("[aeiouAEIOU]", "*");
            words.set(i, modified);
        }

        System.out.println("After:  " + words);

        //15
        ArrayList<Integer> numbers2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        ArrayList<Integer> evenList = new ArrayList<>();
        ArrayList<Integer> oddList = new ArrayList<>();

        for (int num : numbers2) {
            if (num % 2 == 0) {
                evenList.add(num);
            } else {
                oddList.add(num);
            }
        }

        System.out.println("Even: " + evenList);
        System.out.println("Odd: " + oddList);

        //16
        ArrayList<String> days = new ArrayList<>(Arrays.asList("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));

        System.out.println("Original: " + days);
        Collections.rotate(days, 2);
        System.out.println("Rotated by 2: " + days);

        //17
        ArrayList<String> students = new ArrayList<>(Arrays.asList("Eldar", null, "Bob", null, "Charlie", null, "David"));
        for (int i = students.size() - 1; i >= 0; i--) {
            if (students.get(i) == null) {
                students.remove(i);
            }
        }
        System.out.println(students);

        //18
        ArrayList<String> movies2 = new ArrayList<>(Arrays.asList(
                "Inception", "The Godfather", "Up", "Interstellar", "Jaws"
        ));

        if (movies.size() < 2) {
            System.out.println("Список слишком мал.");
            return;
        }

        String longest = "";
        String secondLongest = "";

        for (String title : movies2) {
            if (title.length() > longest.length()) {
                secondLongest = longest;
                longest = title;
            }
            else if (title.length() > secondLongest.length()) {
                secondLongest = title;
            }
        }
        System.out.println("Второе по длине: " + secondLongest);

        //19
        ArrayList<String> fruits2 = new ArrayList<>(Arrays.asList("Apple", "Banana", "Kiwi", "Orange"));
        ArrayList<Integer> lengths = new ArrayList<>();
        for (String fruit : fruits2) {
            int len = fruit.length();
            lengths.add(len);
        }

        System.out.println("Длины:  " + lengths);

        //20
        ArrayList<ArrayList<String>> company = new ArrayList<>();

        ArrayList<String> IT = new ArrayList<>();
        IT.add("Alice");
        IT.add("Bob");

        ArrayList<String> HR = new ArrayList<>();
        HR.add("Charlie");
        HR.add("David");
        HR.add("Eve");

        company.add(IT);
        company.add(HR);

        System.out.println(company);

        for (int i = 0; i < company.size(); i++) {
            System.out.println("Department " + (i + 1) + ": " + company.get(i));
        }
    }
}
