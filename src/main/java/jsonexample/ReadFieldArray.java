package jsonexample;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ReadFieldArray {

    public static void main(String[] args) throws FileNotFoundException {
        String filename = "restaurant-array.json";

        // -------------------------------- //
        // Write data to a JSON file
        // -------------------------------- //
        JsonReader reader = Json.createReader(new FileReader(filename));
        JsonArray jsonArray = reader.readArray();

        // Access and print individual fields
        for (JsonObject jsonObject : jsonArray.getValuesAs(JsonObject.class)) {
            String name = jsonObject.getString("name");
            String type = jsonObject.getString("type");
            String address = jsonObject.getString("address");
            double rating = jsonObject.getJsonNumber("rating").doubleValue();

            System.out.println("Name: " + name);
            System.out.println("Type: " + type);
            System.out.println("Address: " + address);
            System.out.println("rating: " + rating);
            System.out.println("--------------------");
        }
        reader.close();
    }

}
