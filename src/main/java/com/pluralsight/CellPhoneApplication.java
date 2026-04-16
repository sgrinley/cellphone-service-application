package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        CellPhone cellPhone1 = new CellPhone();

//        Setup Scanner
        Scanner scanner = new Scanner(System.in);
        buildPhoneNumber(scanner, cellPhone1);
        display(cellPhone1);
    }
// Creating method
    public static void buildPhoneNumber(Scanner scanner, CellPhone cellPhone) {
        System.out.print("What is the serial number: ");
        int serialNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.println("What model is the phone: ");
        String model = scanner.nextLine();

        System.out.println("Who's the carrier? ");
        String carrier = scanner.nextLine();

        System.out.println("What is the phone: ");
        String phoneNumber = scanner.nextLine();

        System.out.println("Who's the owner? ");
        String owner = scanner.nextLine();

        setPhone(cellPhone, serialNumber, model, carrier, phoneNumber, owner);

    }

    public static void setPhone(CellPhone cellPhone, int serialNumber, String model, String carrier, String phoneNumber, String owner) {
        cellPhone.setSerialNumber(serialNumber);
        cellPhone.setModel(model);
        cellPhone.setCarrier(carrier);
        cellPhone.setPhoneNumber(phoneNumber);
        cellPhone.setOwner(owner);
    }

    public static void display(CellPhone cellPhone) {
        System.out.print(cellPhone.getSerialNumber());
        System.out.print(cellPhone.getModel());
        System.out.print(cellPhone.getCarrier());
        System.out.println(cellPhone.getPhoneNumber());
        System.out.print(cellPhone.getOwner());

    }
}
