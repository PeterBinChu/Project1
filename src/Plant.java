import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Plant {
    private String name;
    private String notes;
    private LocalDate planted;
    private LocalDate watering;
    private int frequencyOfWatering;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("d. M. yyyy");

    // Konstruktor pro všechny atributy
    public Plant(String name, String notes, LocalDate planted, LocalDate watering, int frequencyOfWatering) throws PlantException {
        this.name = name;
        this.notes = notes;
        setPlanted(planted);
        setFrequencyOfWatering(frequencyOfWatering);
        setWatering(watering);
    }

    // Konstruktor: poznámka "", planted i watering = dnes
    public Plant(String name, int frequencyOfWatering) throws PlantException {
        this(name, "", LocalDate.now(), LocalDate.now(), frequencyOfWatering);
    }

    // Konstruktor: totéž + výchozí frekvence 7 dní
    public Plant(String name) throws PlantException {
        this(name, "", LocalDate.now(), LocalDate.now(), 7);
    }

    public String getWateringInfo() {
        LocalDate nextWatering = watering.plusDays(frequencyOfWatering);
        return "Rostlina " + name +
                " byla naposledy zalita dne " + watering.format(FORMATTER) +
                " a další zálivka je doporučena " + nextWatering.format(FORMATTER) + ".";
    }

    public void doWateringNow() {
        this.watering = LocalDate.now();
    }

    // Gettery a settery
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getPlanted() {
        return planted;
    }

    public void setPlanted(LocalDate planted) {
        this.planted = planted;
    }

    public LocalDate getWatering() {
        return watering;
    }

    public void setWatering(LocalDate watering) throws PlantException {
        if (planted != null && watering.isBefore(planted)) {
            throw new PlantException("Datum poslední zálivky nesmí být starší než datum zasazení.");
        }
        this.watering = watering;
    }

    public int getFrequencyOfWatering() {
        return frequencyOfWatering;
    }

    public void setFrequencyOfWatering(int frequencyOfWatering) throws PlantException {
        if (frequencyOfWatering <= 0) {
            throw new PlantException("Frekvence zálivky musí být kladné číslo.");
        }
        this.frequencyOfWatering = frequencyOfWatering;
    }

    @Override
    public String toString() {
        return name + "\t" +
                notes + "\t" +
                frequencyOfWatering + "\t" +
                watering + "\t" +
                planted;
    }
}
