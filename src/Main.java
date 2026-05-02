public class Main {
    public static void main(String[] args) {
        PlantList plantList = new PlantList();

        System.out.println("=== NAČTENÍ SPRÁVNÉHO SOUBORU ===");
        try {
            plantList.loadFromFile("kvetiny.txt");
            for (Plant plant : plantList.getPlants()) {
                System.out.println(plant.getWateringInfo());
            }
        } catch (PlantException e) {
            System.err.println("Chyba při načtení souboru kvetiny.txt: " + e.getMessage());
        }

        System.out.println("\n=== PŘIDÁNÍ NOVÉ KVĚTINY ===");
        try {
            plantList.addPlant(new Plant(
                    "Monstera",
                    "Stojí u okna v obýváku",
                    java.time.LocalDate.of(2024, 6, 1),
                    java.time.LocalDate.of(2026, 3, 10),
                    5
            ));
        } catch (PlantException e) {
            System.err.println("Chyba při přidávání květiny: " + e.getMessage());
        }

        System.out.println("\n=== PŘIDÁNÍ 10 TULIPÁNŮ ===");
        for (int i = 1; i <= 10; i++) {
            try {
                Plant tulipan = new Plant("Tulipán na prodej " + i, 14);
                tulipan.setNotes("Na prodej");
                plantList.addPlant(tulipan);
            } catch (PlantException e) {
                System.err.println("Chyba při přidávání tulipánu: " + e.getMessage());
            }
        }

        System.out.println("\n=== ODEBRÁNÍ 3. KVĚTINY ===");
        if (plantList.getPlants().size() >= 3) {
            plantList.removePlant(2); // třetí pozice = index 2
        }

        System.out.println("\n=== ULOŽENÍ DO SOUBORU ===");
        try {
            plantList.saveToFile("kvetiny-vystup.txt");
            System.out.println("Soubor kvetiny-vystup.txt byl uložen.");
        } catch (PlantException e) {
            System.err.println("Chyba při ukládání: " + e.getMessage());
        }

        System.out.println("\n=== OPĚTOVNÉ NAČTENÍ ULOŽENÉHO SOUBORU ===");
        PlantList loadedAgain = new PlantList();
        try {
            loadedAgain.loadFromFile("kvetiny-vystup.txt");
            for (Plant plant : loadedAgain.getPlants()) {
                System.out.println(plant.getWateringInfo());
            }
        } catch (PlantException e) {
            System.err.println("Chyba při opětovném načtení: " + e.getMessage());
        }

        System.out.println("\n=== SEŘAZENÍ PODLE NÁZVU ===");
        loadedAgain.sortPlants();
        for (Plant plant : loadedAgain.getPlants()) {
            System.out.println(plant.getName() + " | " + plant.getWatering());
        }

        System.out.println("\n=== SEŘAZENÍ PODLE POSLEDNÍ ZÁLIVKY ===");
        loadedAgain.sortPlants(PlantList.BY_WATERING);
        for (Plant plant : loadedAgain.getPlants()) {
            System.out.println(plant.getName() + " | " + plant.getWatering());
        }

        System.out.println("\n=== ROSTLINY, KTERÉ JE TŘEBA ZALÍT ===");
        for (Plant plant : loadedAgain.getPlantsToWater()) {
            System.out.println(plant.getWateringInfo());
        }

        System.out.println("\n=== TEST CHYBNÝCH SOUBORŮ ===");
        testBadFile("kvetiny-spatne-datum.txt");
        testBadFile("kvetiny-spatne-frekvence.txt");
    }

    private static void testBadFile(String filename) {
        PlantList list = new PlantList();
        try {
            list.loadFromFile(filename);
            System.out.println("Soubor " + filename + " byl načten.");
        } catch (PlantException e) {
            System.out.println("Chyba při načtení " + filename + ": " + e.getMessage());
            System.out.println("Pokračuji dál s prázdným seznamem.");
        }
    }
}
