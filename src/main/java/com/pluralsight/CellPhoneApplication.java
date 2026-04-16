package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {

//  PHASE 1: Create Object (Blueprint → Real Object)
        CellPhone cellPhone1 = new CellPhone();

//  PHASE 2: Setup Scanner (to receive input from users)
        Scanner scanner = new Scanner(System.in);
//  PHASE 3: Collect User Data (to ask questions & gather phone info)
        buildPhoneNumber(scanner, cellPhone1);
//  PHASE 4: Display Results (to print phone info stored)
        display(cellPhone1);
    }

//  Creating Method (to collect user input & prepare data for storage)
    public static void buildPhoneNumber(Scanner scanner, CellPhone cellPhone) {
        System.out.print("What is the serial number: ");
        int serialNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.print("What model is the phone: ");
        String model = scanner.nextLine();

        System.out.print("Who's the carrier? ");
        String carrier = scanner.nextLine();

        System.out.print("What is the phone: ");
        String phoneNumber = scanner.nextLine();

        System.out.print("Who's the owner? ");
        String owner = scanner.nextLine();

//  PHASE 3B: Send Data for Storage (Pass all collected data to store inside the object)
        setPhone(cellPhone, serialNumber, model, carrier, phoneNumber, owner);
    }
//  Encapsulate Setters (to store the order data)
    public static void setPhone(CellPhone cellPhone, int serialNumber, String model, String carrier, String phoneNumber, String owner) {
        cellPhone.setSerialNumber(serialNumber);
        cellPhone.setModel(model);
        cellPhone.setCarrier(carrier);
        cellPhone.setPhoneNumber(phoneNumber);
        cellPhone.setOwner(owner);
    }
//  Encapsulate Getters (to print stored data in a readable format)
    public static void display(CellPhone cellPhone) {
        System.out.print(cellPhone.getSerialNumber());
        System.out.print(cellPhone.getModel());
        System.out.print(cellPhone.getCarrier());
        System.out.print(cellPhone.getPhoneNumber());
        System.out.print(cellPhone.getOwner());

    }
}
