package by.bch.stations;

import java.util.List;

/** Формат отчета по списку станций. */
public interface ReportFormat {
    String format(List<Station> stations);
}
