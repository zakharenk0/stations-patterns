package by.bch.stations;

import java.util.List;

/** Markdown-формат отчета: заголовок H1 и нумерованный список. */
public class MarkdownFormat implements ReportFormat {
    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder();
        result.append("# Станции\n");
        for (int i = 0; i < stations.size(); i++) {
            Station station = stations.get(i);
            result.append(i + 1).append(". ").append(station.getName())
                    .append(" - ").append(station.getTracks()).append(" путей\n");
        }
        return result.toString();
    }
}
