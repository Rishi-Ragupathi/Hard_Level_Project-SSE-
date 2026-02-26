

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static boolean all(HashMap<String, List<Integer>> map, String[] query, List<String> DB) {
        if (query.length == 0) return false;
        List<Integer> list;
        if (map.containsKey(query[0])) {
            list = new ArrayList<>(map.get(query[0]));
        } else return false;
        for (int i = 1; i < query.length; i++) {
            if (map.containsKey(query[i])) {
                list.retainAll(map.get(query[i]));
            } else return false;
        }
        if (list.size() == 0) {
            return false;
        }
        System.out.println(list.size() + " persons found:");
        for (int i : list) {
            System.out.println(DB.get(i));
        }
        return true;
    }


    public static boolean any(HashMap<String, List<Integer>> map, String[] query, List<String> DB) {
        if (query.length == 0) {
            return false;
        }
        List<Integer> list = new ArrayList<>();


        for (int i = 0; i < query.length; i++) {
            if (map.containsKey(query[i])) {
                list.addAll(map.get(query[i]));
            }
        }
        if (list.size() == 0) {
            return false;
        }
        System.out.println(list.size() + " persons found:");
        for (int i : list) {
            System.out.println(DB.get(i));
        }
        return true;
    }
    public static boolean none(HashMap<String, List<Integer>> map, String[] query, List<String> DB) {
        if (query.length == 0) return false;
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < query.length; i++) {
            if (map.containsKey(query[i])) {
                list.addAll(map.get(query[i]));
            }
        }
        int n = DB.size();
        if (list.size() == n) return false;
        System.out.println((n - list.size()) + " persons found:");
        for (int i = 0; i < n; i++) {
            if (list.contains(i)) continue;
            System.out.println(DB.get(i));
        }
        return true;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "";


        for (int i = 0; i < (args.length) - 1; i++) {
            if (args[i].equals("--data")) {
                fileName = args[i + 1];
            }
        }

        List<String> peoples = new ArrayList<>();
        if (fileName.isEmpty()) {
            System.out.println("Please enter a file name");
            return;
        }
        if (fileName.endsWith(".txt")) {
            Path path = Paths.get(fileName);
            try {
                double kb  = Files.size(path) / 1024.0;
                if(kb > 200){
                    System.out.println("File size is exceed the limit please enter file less than 200 KB");
                    return;
                }
            } catch (IOException e) {
                System.out.println("Error reading file " + fileName);
                return;
            }
        }
        else{
            System.out.println("Please enter a text file");
            return;
        }


        HashMap<String, List<Integer>> map = new HashMap<>();
        int n = 0;
        try (Scanner scanner = new Scanner(new FileReader(fileName))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim().replaceAll("\\s+", " ");
                peoples.add(line);
                line = line.toLowerCase();
                for (String keyword : line.split(" ")) {
                    map.putIfAbsent(keyword, new ArrayList<>());
                    map.get(keyword).add(n);
                }
                n++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            return;
        }


        int opt = -1;
        while (opt != 0) {
            System.out.println("\n=== Menu ===\n" + "1. Find a person\n" + "2. Print all people\n" + "0. Exit");
            try {
                opt = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\nIncorrect option! Try again.");
                continue;
            }
            switch (opt) {
                case 1:
                    System.out.println("Select a matching strategy: ALL, ANY, NONE");
                    String strategy = sc.nextLine().trim().toLowerCase();


                    System.out.println("\nEnter a name or email to search all suitable people.");
                    String query = sc.nextLine().trim().toLowerCase();
                    switch (strategy) {
                        case "all":
                            if (!all(map, query.replaceAll("\\s+", " ").split(" "), peoples)) {
                                System.out.println("No matching people found.");
                            }
                            break;
                        case "any":
                            if (!any(map, query.replaceAll("\\s+", " ").split(" "), peoples)) {
                                System.out.println("No matching people found.");
                            }
                            break;
                        case "none":
                            if (!none(map, query.replaceAll("\\s+", " ").split(" "), peoples)) {
                                System.out.println("No matching people found.");
                            }
                            break;
                        default:
                            System.out.println("Invalid strategy! Try again.");
                    }
                    break;
                case 2:
                    System.out.println("=== List of people ===");
                    for (String people : peoples) {
                        System.out.println(people);
                    }
                    break;
                case 0:
                    System.out.println("\nBye!");
                    break;
                default:
                    System.out.println("\nIncorrect option! Try again.");
            }
        }
    }
}





