
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();
    private static ParcelBox<StandardParcel> standardParcelBox = new ParcelBox<>(10000); // Максимальный вес 10 кг
    private static ParcelBox<FragileParcel> fragileParcelBox = new ParcelBox<>(10000);
    private static ParcelBox<PerishableParcel> perishableParcelBox = new ParcelBox<>(10000);



    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    updateTrackingStatus();
                    break;
                case 5:
                    showParcelBox();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить статус");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        boolean running = true;
        System.out.println("Выберите тип посылки:");
        System.out.println("1 - Стандартная;");
        System.out.println("2 - Хрупкое;");
        System.out.println("3 - Скоропортящееся;");


        while (running) {
            int command = Integer.parseInt(scanner.nextLine());

            System.out.println("Напишите краткое описание о посылке:");
            String description = scanner.nextLine();

            System.out.println("Укажите вес посылки в граммах:");
            int weight = Integer.parseInt(scanner.nextLine());

            System.out.println("Напишите адрес места назначения:");
            String deliveryAddress = scanner.nextLine();

            System.out.println("Укажите день месяца, в который посылка была отправлена:");
            int sendDay = Integer.parseInt(scanner.nextLine());

            switch (command) {
                case 1:
                    StandardParcel standardParcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
                    allParcels.add(standardParcel);
                    standardParcelBox.addParcel(standardParcel);
                    running = false;
                    break;
                case 2:
                    FragileParcel fragileParcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
                    allParcels.add(fragileParcel);
                    trackableParcels.add(fragileParcel);
                    fragileParcelBox.addParcel(fragileParcel);
                    running = false;
                    break;
                case 3:
                    System.out.println("Укажите срок в днях, за который посылка не испортится:");
                    int timeToLive = Integer.parseInt(scanner.nextLine());
                    PerishableParcel perishableParcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
                    allParcels.add(perishableParcel);
                    perishableParcelBox.addParcel(perishableParcel);
                    running = false;
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
                    // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
            }
        }
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            System.out.println(parcel.packageItem());
            System.out.println(parcel.deliver());
            // Пройти по allParcels, вызвать packageItem() и deliver()
        }
    }

    private static void calculateCosts() {
        int summ = 0;
        for (Parcel parcel : allParcels) {
            summ += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + summ);
        //Посчитать общую стоимость всех доставок и вывести на экран
    }

    private static void updateTrackingStatus() {
        if (trackableParcels.isEmpty()) {
            System.out.println("Посылок нет.");
            return;
        }
        System.out.println("Введите новое местоположение:");
        String newLocation = scanner.nextLine();
        for (Trackable trackable : trackableParcels) {
            trackable.reportStatus(newLocation);
        }
    }
        private static void showParcelBox() {
            System.out.println("Выберите тип коробки:");
            System.out.println("1 — Стандартные посылки");
            System.out.println("2 — Хрупкие посылки");
            System.out.println("3 — Скоропортящиеся посылки");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    List<StandardParcel> standardParcels = standardParcelBox.getAllParcels();
                    System.out.println("Содержимое коробки со стандартными посылками:");
                    for (StandardParcel parcel : standardParcels) {
                        System.out.println(parcel.description);
                    }
                    break;
                case 2:
                    List<FragileParcel> fragileParcels = fragileParcelBox.getAllParcels();
                    System.out.println("Содержимое коробки с хрупкими посылками:");
                    for (FragileParcel parcel : fragileParcels) {
                        System.out.println(parcel.description);
                    }
                    break;
                case 3:
                    List<PerishableParcel> perishableParcels = perishableParcelBox.getAllParcels();
                    System.out.println("Содержимое коробки со скоропортящимися посылками:");
                    for (PerishableParcel parcel : perishableParcels) {
                        System.out.println(parcel.description);
                    }
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
}
