package lms.util;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public final class CsvExporter {

    private CsvExporter() {}

    public static void export(String filePath, List<String> headers, List<List<String>> rows) {
        try (FileWriter writer = new FileWriter(filePath)) {
            if (headers != null && !headers.isEmpty()) {
                writer.write(String.join(",", headers));
                writer.write(System.lineSeparator());
            }
            if (rows != null) {
                for (List<String> row : rows) {
                    writer.write(buildRow(row));
                    writer.write(System.lineSeparator());
                }
            }
            System.out.println("CSV exported to " + filePath);
        } catch (IOException e) {
            System.err.println("Unable to export CSV: " + e.getMessage());
        }
    }

    private static String buildRow(List<String> values) {
        if (values == null || values.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(escape(values.get(i)));
        }
        return sb.toString();
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        boolean needsQuote = value.contains(",") || value.contains("\"") || value.contains("\n");
        String sanitized = value.replace("\"", "\"\"");
        return needsQuote ? "\"" + sanitized + "\"" : sanitized;
    }
}

