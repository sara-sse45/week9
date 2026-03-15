package main;

public class Main {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        GravelCar gravelCar = new GravelCar("Toyota", "GR Yaris", 380);
        AsphaltCar asphaltCar = new AsphaltCar("Hyundai", "i20 N", 360);

        Driver ogier = new Driver("Sebastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tanak", "Estonia", asphaltCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland (Jyvaskyla)");

        race1.recordResult(ogier, 1);
        race1.recordResult(tanak, 2);
        race1.recordResult(rovanpera, 3);
        race1.recordResult(neuville, 4);

        manager.addRace(race1);

        ogier.setCar(asphaltCar);
        rovanpera.setCar(asphaltCar);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally (Monaco)");

        race2.recordResult(rovanpera, 1);
        race2.recordResult(neuville, 2);
        race2.recordResult(ogier, 3);
        race2.recordResult(tanak, 4);

        manager.addRace(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");

        int position = 1;
        for (Driver d : ChampionshipManager.getStandings()) {
            System.out.println(position++ + ". " +
                    d.getName() + " (" + d.getCountry() + "): " +
                    d.getTotalPoints() + " points");
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");

        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + ChampionshipManager.getDrivers().size());
        System.out.println("Total Races: " + ChampionshipStatistics.totalRacesHeld());
        System.out.println("Average Points Per Driver: " + ChampionshipStatistics.averagePointsPerDriver());
        System.out.println("Most Successful Country: " + ChampionshipStatistics.mostSuccessfulCountry());
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints());

        System.out.println("\n===== RACE RESULTS =====");

        for (RaceResult race : ChampionshipManager.getRaces()) {

            System.out.println("Race: " + race.getRaceName());

            int positionCounter = 1;

            for (Driver driver : race.getResults().keySet()) {

                int points = race.getResults().get(driver);

                System.out.println(" Position " + positionCounter + ": "
                        + driver.getName() + " - " + points + " points");

                positionCounter++;
            }
        }

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");

        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}