package com.currencyconverter.servlet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

import org.json.JSONObject;

public class CurrencyDAO {

    private static Map<String, Double> rates = new HashMap<>();
    private static Map<String, String> names = new HashMap<>();

    static {
        // Add currency names for dropdowns
        names.put("USD", "US Dollar");
        names.put("INR", "Indian Rupee");
        names.put("EUR", "Euro");
        names.put("GBP", "British Pound");
        names.put("JPY", "Japanese Yen");
        names.put("AUD", "Australian Dollar");

        // Initially populate rates
        fetchRates("USD");
    }

    // Fetch live rates from API
    public static void fetchRates(String baseCurrency) {
        try {
            String apiUrl = "https://open.er-api.com/v6/latest/" + baseCurrency;
            HttpURLConnection connection = (HttpURLConnection) new URL(apiUrl).openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject json = new JSONObject(response.toString());
            JSONObject jsonRates = json.getJSONObject("rates");

            rates.clear();
            for (String code : names.keySet()) {
                if (jsonRates.has(code)) {
                    rates.put(code, jsonRates.getDouble(code));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to fetch live rates, using old rates.");
        }
    }

    // Get rate for a currency
    public static double getRate(String code) {
        // If rate not found, default to 1
        return rates.getOrDefault(code, 1.0);
    }

    // Get list of all currencies
    public static List<Currency> getAll() {
        List<Currency> list = new ArrayList<>();
        for (String code : names.keySet()) {
            list.add(new Currency(code, names.get(code)));
        }
        return list;
    }

    // Currency class for dropdown
    public static class Currency {
        private String code;
        private String name;

        public Currency(String code, String name) {
            this.code = code;
            this.name = name;
        }

        public String getCode() { return code; }
        public String getName() { return name; }
    }
}
