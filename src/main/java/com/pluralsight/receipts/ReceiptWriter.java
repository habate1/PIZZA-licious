package com.pluralsight.receipts;

import com.pluralsight.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void save(Order order) {
        // 1. Build the file name from the current date and time,
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = now.format(formatter) + ".txt";

        // 2. Make the receipts folder if it doesn't exist yet
        File folder = new File("receipts");
        folder.mkdirs();

        // 3. write the order summary into the file.
        // try-catch closes the file on its own
        File file = new File(folder, fileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("PIZZA-licious Receipt");
            writer.newLine();
            writer.write(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.newLine();
            writer.newLine();
            writer.write(order.getSummary());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Could not save the receipt: " + e.getMessage());
        }
        // check if receipt folder has been created
        //System.out.println("Saving to: " + file.getAbsolutePath());
    }
}
