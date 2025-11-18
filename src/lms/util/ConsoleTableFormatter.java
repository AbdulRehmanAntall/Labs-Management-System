package lms.util;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class ConsoleTableFormatter {

    private ConsoleTableFormatter() {}

    public static void printTable(String title, List<String> headers, List<List<String>> rows) {
        if (headers == null || headers.isEmpty()) {
            System.out.println("No data to print.");
            return;
        }
        List<Integer> widths = new ArrayList<>();
        for (String header : headers) {
            widths.add(header.length());
        }
        if (rows != null) {
            for (List<String> row : rows) {
                for (int i = 0; i < headers.size(); i++) {
                    String value = (row != null && i < row.size() && row.get(i) != null) ? row.get(i) : "";
                    widths.set(i, Math.max(widths.get(i), value.length()));
                }
            }
        }

        if (title != null && !title.isBlank()) {
            System.out.println("\n" + title);
        }

        String border = buildBorder(widths);
        System.out.println(border);
        System.out.println(buildRow(headers, widths));
        System.out.println(border);
        if (rows != null && !rows.isEmpty()) {
            for (List<String> row : rows) {
                System.out.println(buildRow(row, widths));
            }
        } else {
            System.out.println(buildRow(
                    headers.stream().map(h -> "-").collect(Collectors.toList()),
                    widths));
        }
        System.out.println(border);
    }

    private static String buildBorder(List<Integer> widths) {
        StringBuilder sb = new StringBuilder("+");
        for (int width : widths) {
            sb.append("-".repeat(width + 2)).append("+");
        }
        return sb.toString();
    }

    private static String buildRow(List<String> values, List<Integer> widths) {
        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < widths.size(); i++) {
            String value = (values != null && i < values.size() && values.get(i) != null)
                    ? values.get(i)
                    : "";
            sb.append(" ")
                    .append(padRight(value, widths.get(i)))
                    .append(" |");
        }
        return sb.toString();
    }

    private static String padRight(String value, int width) {
        if (value.length() >= width) {
            return value;
        }
        return value + " ".repeat(width - value.length());
    }
}

