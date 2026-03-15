package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private static List<Driver> drivers = new ArrayList<>();
    private static List<RaceResult> races = new ArrayList<>();

    private ChampionshipManager() {
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRace(RaceResult race) {
        races.add(race);
    }

    public static List<Driver> getStandings() {
        drivers.sort(Comparator.comparingInt(Driver::getTotalPoints).reversed());
        return drivers;
    }

    public static Driver getLeadingDriver() {
        return drivers.stream()
                .max(Comparator.comparingInt(Driver::getTotalPoints))
                .orElse(null);
    }

    public static int getTotalChampionshipPoints() {
        return drivers.stream()
                .mapToInt(Driver::getTotalPoints)
                .sum();
    }

    public static List<RaceResult> getRaces() {
        return races;
    }

    public static List<Driver> getDrivers() {
        return drivers;
    }
}