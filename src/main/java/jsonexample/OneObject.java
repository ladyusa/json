package jsonexample;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;

import java.io.*;

public class OneObject {
    public static void main(String[] args) throws IOException {
        String filename = "restaurant-one.json";

        // -------------------------------- //
        // Write data to a JSON file
        // -------------------------------- //
        Restaurant restaurant = new Restaurant("Art of Coffee", "Cafe", "KU", 4.8);

        Jsonb jsonb = JsonbBuilder.create();

        // serialize to JSON: แปลง object เป็น JSON String
        String result = jsonb.toJson(restaurant);

        PrintWriter out = new PrintWriter(new FileWriter(filename));
        out.print(result);
        out.close();

        // --------------------------------------- //
        // Read a JSON file to an associated object
        // --------------------------------------- //

        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line = reader.readLine();

        // deserialize from JSON
        Restaurant r = jsonb.fromJson(line, Restaurant.class);
        System.out.println(r);

        // --------------------------------------- //
        // หากต้องการคนให้อ่านไฟล์ json ง่าย
        // (แต่เขียนโค่้ดอ่านยากขึ้น การอ่านจะต้องวนลูปอ่านทีละบรรทัด)
        // สามารถเพิ่ม config ตอน create json ได้ดังนี้
        // --------------------------------------- //

//        JsonbConfig config = new JsonbConfig()
//                .withFormatting(true);
//        Jsonb jsonb = JsonbBuilder.create(config);

    }
}
