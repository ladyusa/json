package jsonexample;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ArrayObject {

    public static void main(String[] args) throws IOException {

        String filename = "restaurant-array.json";

        // -------------------------------- //
        // Write data to a JSON file
        // -------------------------------- //
        List<Restaurant> restaurants = new ArrayList<>();
        restaurants.add(new Restaurant("Art of Coffee", "Cafe", "KU", 4.8));
        restaurants.add(new Restaurant("Chai 4", "Noodle", "Ladprao", 5.0));

        Jsonb jsonb = JsonbBuilder.create();

        // serialize to JSON: แปลง object เป็น JSON String
        String result = jsonb.toJson(restaurants);

        PrintWriter out = new PrintWriter(new FileWriter(filename));
        out.print(result);
        out.close();

        // --------------------------------------- //
        // Read a JSON file to an associated object
        // --------------------------------------- //

        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line = reader.readLine();

        // deserialize from JSON
        Type type = new ArrayList<Restaurant>(){}.getClass().getGenericSuperclass();
        List<Restaurant> restaurantList = jsonb.fromJson(line, type);
        for (Restaurant r : restaurantList) {
            System.out.println(r);
        }

    }

}
