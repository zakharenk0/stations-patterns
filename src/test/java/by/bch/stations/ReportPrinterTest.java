package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Проверка задания 1. После замены цепочки if здесь должен пройти тот же тест. */
class ReportPrinterTest {
    private final List<Station> stations = List.of(new Station("Минск", StationType.FREIGHT, 8));

    @Test
    void textFormat() {
        assertEquals("Минск - 8 путей\n", new ReportPrinter().print(stations, "text"));
    }

    @Test
    void csvFormat() {
        assertEquals("name;type;tracks\nМинск;FREIGHT;8\n", new ReportPrinter().print(stations, "csv"));
    }

    @Test
    void htmlFormat() {
        assertEquals("<ul>\n<li>Минск (8)</li>\n</ul>\n", new ReportPrinter().print(stations, "html"));
    }

    @Test
    void unknownFormat() {
        assertThrows(IllegalArgumentException.class, () -> new ReportPrinter().print(stations, "pdf"));
    }

    @Test
    void markdownFormat() {
        assertEquals("# Станции\n1. Минск - 8 путей\n",
                new ReportPrinter().print(stations, "markdown"));
    }
}
