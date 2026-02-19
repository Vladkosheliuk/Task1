package com.example.repository;

import com.example.model.Beverage;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class FileBeverageRepository implements BeverageRepository {

    private final List<Beverage> beverages = new ArrayList<>();

    public FileBeverageRepository(String filePath) {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(getClass().getClassLoader().getResourceAsStream(filePath))
        )) {
            if (reader == null) {
                throw new RuntimeException("File '" + filePath + "' not found in resources");
            }
            reader.lines().forEach(line -> {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    double price = Double.parseDouble(parts[1].trim());
                    beverages.add(new Beverage(name, price));
                }
            });
        } catch (Exception e) {
            throw new RuntimeException("Failed to read beverages from file", e);
        }
    }

    @Override
    public String findAll() {
        StringBuilder sb = new StringBuilder("Data from FILE repository:\n");
        for (Beverage b : beverages) {
            sb.append(b).append("\n");
        }
        return sb.toString();
    }
}
