package by.bch.stations;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

/** Выдает описание станции. */
public class StationDescriber {
    private final Map<StationType, Function<Station, String>> descriptions = new EnumMap<>(StationType.class);

    public StationDescriber() {
        descriptions.put(StationType.PASSENGER,
                station -> return station.getName() + ": пассажирская станция, посадка и высадка");
        descriptions.put(StationType.FREIGHT,
                station -> return station.getName() + ": грузовая станция, погрузка и выгрузка");
        descriptions.put(StationType.SORTING,
                station -> return station.getName() + ": сортировочная станция, формирование составов");
    }

    public String describe(Station station) {
        Function<Station, String> description = descriptions.get(station.getType());
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }
        return description.apply(station);
    }
}
