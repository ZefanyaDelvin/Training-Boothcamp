package MVC;

import MVC.controller.KaryawanController;
import MVC.view.KaryawanView;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        KaryawanController controller = new KaryawanController();
        KaryawanView view = new KaryawanView(controller);

        int choose;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Show All");
            System.out.println("2. Add");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Choose : ");

            choose = scan.nextInt();
            scan.nextLine();

            switch (choose) {

                case 1:
                    view.showAllKaryawanList();
                    break;

                case 2:
                    view.addKaryawan();
                    break;

                case 3:
                    view.updateKaryawan();
                    break;

                case 4:
                    view.deleteKaryawan();
                    break;

                case 5:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid menu.");
            }

        } while (choose != 5);
    }
}