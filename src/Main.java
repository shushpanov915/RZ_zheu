import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Main extends Application {

    private static ArrayList<Brigade> brigades = new ArrayList<>();
    private static ArrayList<House> houses = new ArrayList<>();
    private static ArrayList<Transport> freeTransport = new ArrayList<>();

    private static int allTime = 0;
    private static int repairs = 0;
    private static int electricTime = 0;
    private static int electricRepairs = 0;
    private static int plumbingTime = 0;
    private static int plumbingRepairs = 0;
    private static int buildingTime = 0;
    private static int buildingRepairs = 0;
    private static int toolTime = 0;
    private static int toolRepairs = 0;
    private static int simpleTime = 0;
    private static int stepCount = 0;
    private static int simpleRepairs = 0;

    private TextArea area;

    public static void main(String[] args) {
        initData();
        launch(args);
    }

    public static void initData() {
        Transport car1 = new Transport("Машина 1", 50);
        Transport car2 = new Transport("Машина 2", 40);
        Transport car3 = new Transport("Машина 3", 60);

        Brigade brig1 = new ElectricBrigade("Бригада 1", true);
        Brigade brig2 = new PlumbingBrigade("Бригада 2", false);
        Brigade brig3 = new BuildingBrigade("Бригада 3", true);

        brig1.setTransport(car1);
        brig2.setTransport(car2);

        brigades.add(brig1);
        brigades.add(brig2);
        brigades.add(brig3);

        freeTransport.add(car3);

        House h1 = new House("Дом 1", 20);

        h1.addEquipment(new Equipment("Проводка", "электрика", 90, true));
        h1.addEquipment(new Equipment("Трубы", "сантехника", 95, false));
        h1.addEquipment(new Equipment("Стена", "строительство", 80, false));

        houses.add(h1);
    }

    @Override
    public void start(Stage stage) {
        area = new TextArea();

        Button stepButton = new Button("Шаг");
        Button statButton = new Button("Статистика");
        Button brigadesButton = new Button("Бригады");
        Button equipmentButton = new Button("Оборудование");
        Button sortBrigadesButton = new Button("Сортировать бригады");
        Button sortEquipmentButton = new Button("Сортировать оборудование");

        ComboBox<String> brigadeSortBox = new ComboBox<>();
        brigadeSortBox.getItems().addAll("По типу", "По транспорту", "По состоянию");
        brigadeSortBox.setValue("По типу");

        ComboBox<String> equipmentSortBox = new ComboBox<>();
        equipmentSortBox.getItems().addAll("По расстоянию", "По назначению");
        equipmentSortBox.setValue("По расстоянию");

        stepButton.setOnAction(e -> step());
        statButton.setOnAction(e -> showStatistics());
        brigadesButton.setOnAction(e -> showBrigades());
        equipmentButton.setOnAction(e -> showEquipment());
        sortBrigadesButton.setOnAction(e -> sortBrigades(brigadeSortBox.getValue()));
        sortEquipmentButton.setOnAction(e -> sortEquipment(equipmentSortBox.getValue()));

        VBox root = new VBox();

        root.getChildren().addAll(stepButton, statButton, brigadesButton, brigadeSortBox, sortBrigadesButton, equipmentButton, equipmentSortBox, sortEquipmentButton, area);

        Scene scene = new Scene(root, 700, 600);

        stage.setTitle("ЖЭУ");
        stage.setScene(scene);
        stage.show();
    }

    public void step() {
        stepCount++;

        for (Transport t : freeTransport) {
            t.stepRepair();
        }

        for (House house : houses) {
            for (Equipment equip : house.getEquipments()) {
                equip.increaseWear();

                if (equip.getWear() >= 100) {
                    for (Brigade brig : brigades) {
                        if (brig.canRepair(equip)) {
                            int time = brig.repair(house, equip, freeTransport);

                            allTime += time;
                            repairs++;

                            if (equip.getType().equals("электрика")) {
                                electricTime += time;
                                electricRepairs++;
                            }

                            if (equip.getType().equals("сантехника")) {
                                plumbingTime += time;
                                plumbingRepairs++;
                            }

                            if (equip.getType().equals("строительство")) {
                                buildingTime += time;
                                buildingRepairs++;
                            }

                            if (equip.isNeedTool()) {
                                toolTime += time;
                                toolRepairs++;
                            } else {
                                simpleTime += time;
                                simpleRepairs++;
                            }

                            break;
                        }
                    }
                }
            }
        }

        area.clear();
        area.appendText("Шаг выполнен (" + stepCount + ")");
    }

    public void showStatistics() {
        area.clear();
        area.appendText("СТАТИТСИКА\n\n");

        if (repairs > 0) {
            area.appendText("Среднее время ремонта: " + (allTime / repairs) + "\n");

            if (electricRepairs > 0) {
                area.appendText("Электрика: " + (electricTime / electricRepairs) + "\n");
            }

            if (plumbingRepairs > 0) {
                area.appendText("Сантехника: " + (plumbingTime / plumbingRepairs) + "\n");
            }

            if (buildingRepairs > 0) {
                area.appendText("Строительство: " + (buildingTime / buildingRepairs) + "\n");
            }

            if (toolRepairs > 0) {
                area.appendText("Со специнструментом: " + (toolTime / toolRepairs) + "\n");
            }

            if (simpleRepairs > 0) {
                area.appendText("Без специнструмента: " + (simpleTime / simpleRepairs) + "\n");
            }
        }
    }

    public void showBrigades() {
        area.clear();
        area.appendText("БРИГАДЫ\n\n");

        for (Brigade b : brigades) {
            String transportText = "нет";

            if (b.getTransport() != null) {
                transportText = "есть";
            }

            area.appendText(b.getName() + " | " + b.getType() + " | " + transportText + " | " + b.getState() + "\n");
        }
    }

    public void showEquipment() {
        area.clear();
        area.appendText("ОБОРУДОВАНИЕ\n\n");

        for (House h : houses) {
            for (Equipment e : h.getEquipments()) {
                if (e.getWear() > 50) {
                    area.appendText(h.getName() + " | " + h.getDistance() + " км | " + e.getName() + " | " + e.getType() + " | " + e.getWear() + "%\n");
                }
            }
        }
    }

    public void sortBrigades(String type) {

        for (int i = 0; i < brigades.size() - 1; i++) {

            for (int j = i + 1; j < brigades.size(); j++) {

                Brigade a = brigades.get(i);
                Brigade b = brigades.get(j);

                boolean needSwap = false;

                if (type.equals("По типу")) {

                    if (a.getType().compareTo(b.getType()) > 0) {
                        needSwap = true;
                    }
                }

                if (type.equals("По состоянию")) {

                    if (a.getState().compareTo(b.getState()) > 0) {
                        needSwap = true;
                    }
                }

                if (type.equals("По транспорту")) {

                    if (a.getTransport() == null && b.getTransport() != null) {
                        needSwap = true;
                    }
                }

                if (needSwap) {

                    brigades.set(i, b);
                    brigades.set(j, a);
                }
            }
        }

        showBrigades();
    }

    public void sortEquipment(String type) {

        if (type.equals("По расстоянию")) {

            for (int i = 0; i < houses.size() - 1; i++) {

                for (int j = i + 1; j < houses.size(); j++) {

                    if (houses.get(i).getDistance() > houses.get(j).getDistance()) {

                        House k = houses.get(i);
                        houses.set(i, houses.get(j));
                        houses.set(j, k);
                    }
                }
            }
        }

        if (type.equals("По назначению")) {

            for (House h : houses) {

                ArrayList<Equipment> listequip = h.getEquipments();

                for (int i = 0; i < listequip.size() - 1; i++) {

                    for (int j = i + 1; j < listequip.size(); j++) {

                        if (listequip.get(i).getType().compareTo(listequip.get(j).getType()) > 0) {

                            Equipment k = listequip.get(i);
                            listequip.set(i, listequip.get(j));
                            listequip.set(j, k);
                        }
                    }
                }
            }
        }

        showEquipment();
    }
}