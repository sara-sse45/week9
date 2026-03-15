package main;

import java.util.HashMap;
import java.util.Map;

public class ChampionshipStatistics {

    public static double averagePointsPerDriver() {

        int totalPoints = ChampionshipManager.getTotalChampionshipPoints();
        int totalDrivers = ChampionshipManager.getDrivers().size();

        return (double) totalPoints / totalDrivers;
    }

    public static String mostSuccessfulCountry() {

        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver d : ChampionshipManager.getDrivers()) {

            countryPoints.put(
                    d.getCountry(),
                    countryPoints.getOrDefault(d.getCountry(), 0) + d.getTotalPoints()
            );
        }

        return countryPoints.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }

    public static int totalRacesHeld() {
        return ChampionshipManager.getRaces().size();
    }
}