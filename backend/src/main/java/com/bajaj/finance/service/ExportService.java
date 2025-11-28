package com.bajaj.finance.service;

import com.bajaj.finance.model.Transaction;
import com.bajaj.finance.model.User;
import com.opencsv.CSVWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.time.LocalDate;
import java.util.List;

@Service
public class ExportService {

    @Autowired
    private TransactionService transactionService;

    public byte[] exportTransactionsToCSV(User user, LocalDate startDate, LocalDate endDate) {
        try {
            List<Transaction> transactions = transactionService.getTransactionsByDateRange(user, startDate, endDate);
            
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            CSVWriter writer = new CSVWriter(new OutputStreamWriter(outputStream));
            
            // Write header
            String[] header = {"Date", "Type", "Category", "Description", "Amount", "Payment Method", "Notes"};
            writer.writeNext(header);
            
            // Write data
            for (Transaction transaction : transactions) {
                String[] data = {
                    transaction.getTransactionDate().toString(),
                    transaction.getType().toString(),
                    transaction.getCategory().getName(),
                    transaction.getDescription(),
                    transaction.getAmount().toString(),
                    transaction.getPaymentMethod() != null ? transaction.getPaymentMethod() : "",
                    transaction.getNotes() != null ? transaction.getNotes() : ""
                };
                writer.writeNext(data);
            }
            
            writer.close();
            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error exporting to CSV: " + e.getMessage());
        }
    }

    public byte[] exportTransactionsToPDF(User user, LocalDate startDate, LocalDate endDate) {
        try {
            List<Transaction> transactions = transactionService.getTransactionsByDateRange(user, startDate, endDate);
            
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            
            com.itextpdf.kernel.pdf.PdfWriter writer = new com.itextpdf.kernel.pdf.PdfWriter(outputStream);
            com.itextpdf.kernel.pdf.PdfDocument pdf = new com.itextpdf.kernel.pdf.PdfDocument(writer);
            com.itextpdf.layout.Document document = new com.itextpdf.layout.Document(pdf);
            
            // Add title
            document.add(new com.itextpdf.layout.element.Paragraph("Transaction Report")
                    .setFontSize(20)
                    .setBold());
            
            document.add(new com.itextpdf.layout.element.Paragraph(
                    "Period: " + startDate + " to " + endDate)
                    .setFontSize(12));
            
            document.add(new com.itextpdf.layout.element.Paragraph("User: " + user.getFullName())
                    .setFontSize(12));
            
            document.add(new com.itextpdf.layout.element.Paragraph("\n"));
            
            // Create table
            com.itextpdf.layout.element.Table table = new com.itextpdf.layout.element.Table(6);
            table.addHeaderCell("Date");
            table.addHeaderCell("Type");
            table.addHeaderCell("Category");
            table.addHeaderCell("Description");
            table.addHeaderCell("Amount");
            table.addHeaderCell("Payment");
            
            // Add data
            for (Transaction transaction : transactions) {
                table.addCell(transaction.getTransactionDate().toString());
                table.addCell(transaction.getType().toString());
                table.addCell(transaction.getCategory().getName());
                table.addCell(transaction.getDescription());
                table.addCell(transaction.getAmount().toString());
                table.addCell(transaction.getPaymentMethod() != null ? transaction.getPaymentMethod() : "");
            }
            
            document.add(table);
            
            // Add summary
            Double totalIncome = transactionService.getTotalIncome(user, startDate, endDate);
            Double totalExpense = transactionService.getTotalExpense(user, startDate, endDate);
            
            document.add(new com.itextpdf.layout.element.Paragraph("\n"));
            document.add(new com.itextpdf.layout.element.Paragraph("Total Income: ₹" + totalIncome));
            document.add(new com.itextpdf.layout.element.Paragraph("Total Expense: ₹" + totalExpense));
            document.add(new com.itextpdf.layout.element.Paragraph("Balance: ₹" + (totalIncome - totalExpense)));
            
            document.close();
            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error exporting to PDF: " + e.getMessage());
        }
    }
}
