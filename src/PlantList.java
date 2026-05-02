import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PlantList {
    private List<Plant> plants = new ArrayList<>();

    public static final Comparator<Plant> BY_NAME =
            Comparator.comparing(Plant::getName, String.CASE_INSENSITIVE_ORDER);

    public static final Comparator<Plant> BY_WATERING =
            Comparator.comparing(Plant::getWatering);

    public void addPlant(Plant plant) {
        plants.add(plant);
    }

    public Plant getPlant(int index) {
        return plants.get(index);
    }

    public void removePlant(int index) {
        plants.remove(index);
    }

    public List<Plant> getPlants() {
        return new ArrayList<>(plants);
    }

    public List<Plant> getPlantsToWater() {
        List<Plant> result = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (Plant plant : plants) {
            LocalDate nextWatering = plant.getWatering().plusDays(plant.getFrequencyOfWatering());
            if (nextWatering.isBefore(today) || nextWatering.isEqual(today)) {
                result.add(plant);
            }
        }

        return result;
    }

    public void sortPlants() {
        plants.sort(BY_NAME);
    }

    public void sortPlants(Comparator<Plant> comparator) {
        plants.sort(comparator);
    }

    public void loadFromFile(String filename) throws PlantException {
        plants.clear();

        try {
            List<String> lines = Files.readAllLines(Path.of(filename));

            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);

                if (line.isBlank()) {
                    continue;
                }

                String[] items = line.split("\t", -1);
                if (items.length != 5) {
                    throw new PlantException("Chybný počet položek na řádku " + (i + 1) + ": " + line);
                }

                try {
                    String name = items[0];
                    String notes = items[1];
                    int frequency = Integer.parseInt(items[2]);
                    LocalDate watering = LocalDate.parse(items[3]);
                    LocalDate planted = LocalDate.parse(items[4]);

                    Plant plant = new Plant(name, notes, planted, watering, frequency);
                    plants.add(plant);

                } catch (NumberFormatException e) {
                    throw new PlantException("Chybná frekvence zálivky na řádku " + (i + 1) + ": " + items[2]);
                } catch (DateTimeParseException e) {
                    throw new PlantException("Chybné datum na řádku " + (i + 1) + ": " + line);
                }
            }

        } catch (IOException e) {
            throw new PlantException("Chyba při čtení souboru: " + e.getMessage());
        }
    }

    public void saveToFile(String filename) throws PlantException {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filename))) {
            for (Plant plant : plants) {
                writer.write(plant.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new PlantException("Chyba při zápisu do souboru: " + e.getMessage());
        }
    }
}
