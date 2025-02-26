package com.example.MD;

import org.json.JSONException;
import org.json.JSONObject;

public class Orderitem {

        private String itemName;
        private double price;
        private int quantity;

        // Constructor
        public Orderitem(String itemName, double price, int quantity) {
            this.itemName = itemName;
            this.price = price;
            this.quantity = quantity;
        }

        // Getters and Setters
        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        // Convert object to JSON string (for sending to API)
        public String toJson() {
            JSONObject jsonObject = new JSONObject();
            try {
                jsonObject.put("item_name", itemName);
                jsonObject.put("price", price);
                jsonObject.put("quantity", quantity);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jsonObject.toString();
        }
    }
