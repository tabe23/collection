package utils;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Sportif;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class JsonHandler {

    private static final Gson gson = new Gson();

    public static void exportToJson(ArrayList<Sportif> sportifs, String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(sportifs, writer);
        }
    }

    public static ArrayList<Sportif> importFromJson(String filePath) throws IOException {
        try (FileReader reader = new FileReader(filePath)) {
            Type listType = new TypeToken<ArrayList<Sportif>>() {}.getType();
            return gson.fromJson(reader, listType);
        }
    }
}

