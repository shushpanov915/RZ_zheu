import java.util.ArrayList;

public class House {

    private String name;
    private int distance;
    private ArrayList<Equipment> equipments;

    public House(String name, int distance) {
        this.name = name;
        this.distance = distance;
        equipments = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    public ArrayList<Equipment> getEquipments() {
        return equipments;
    }

    public void addEquipment(Equipment equipment) {
        equipments.add(equipment);
    }
}