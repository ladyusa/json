package jsonexample;

import jakarta.json.*;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ReadFieldOneObject {

    public static void main(String[] args) throws FileNotFoundException {
        String filename = "restaurant-one.json";

        // -------------------------------- //
        // Write data to a JSON file
        // -------------------------------- //
        JsonReader reader = Json.createReader(new FileReader(filename));
        JsonObject jsonObject = reader.readObject();

        // Access and print individual fields
        String name = jsonObject.getString("name");
        String type = jsonObject.getString("type");
        String address = jsonObject.getString("address");
        double rating = jsonObject.getJsonNumber("rating").doubleValue();

        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Address: " + address);
        System.out.println("rating: " + rating);

        reader.close();
    }

}
