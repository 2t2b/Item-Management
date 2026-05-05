import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Inventory inv = new Inventory();

        System.out.println("----Invetory Management----");

        while (true) {
            System.out.println("1. Add");
            System.out.println("2. View");
            System.out.println("3. Update ");
            System.out.println("4. Delete");
            System.out.println("5. Search");
            System.out.println("6. Sell Item");
            System.out.println("7. Restock");
            System.out.println("8. Exit");

            int choice = scanner.nextInt();

            if (choice == 1) {
                try {
                    System.out.println("id: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("name: ");
                    String name = scanner.nextLine();

                    System.out.println("quantiy: ");
                    int quantity = scanner.nextInt();

                    System.out.println("price: ");
                    double price = scanner.nextDouble();

                    inv.add(new Product(name, id, quantity, price));
                    inv.save();
                    
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! \n");
                    scanner.nextLine();
                }
            }

            else if (choice == 2) {
                inv.view();
            }

            else if (choice == 3) {
                try {
                    System.out.println("Enter id: ");
                    int id = scanner.nextInt();
                    Product p = inv.search(id);

                    scanner.nextLine();

                    if (p != null) {
                        System.out.println("Enter new quantity(enter -1 to skip)");
                        int quantity = scanner.nextInt();

                        System.out.println("Enter new price(enter -1 to skip)");
                        double price = scanner.nextDouble();

                        if (quantity == -1) {
                            quantity = p.quantity;
                        }

                        if (price == -1) {
                            price = p.price;
                        }

                        inv.update(id, quantity, price);
                        inv.save();
                    } else {
                        System.out.println("not found");
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! \n");
                    scanner.nextLine();
                }
            }

            else if (choice == 4) {
                try {
                    System.out.println("Enter id");
                    int id = scanner.nextInt();
                    inv.delete(id);
                    inv.save();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! \n");
                    scanner.nextLine();
                }
            }

            else if (choice == 5) {
                scanner.nextLine();

                System.out.println("How do you want to search?");
                System.out.println("1. By ID");
                System.out.println("2. By Name");
                System.out.print("Select (1-2): ");

                String subChoice = scanner.nextLine();
                Product p = null;

                if (subChoice.equals("1")) {
                    try {
                        System.out.print("Enter ID: ");
                        int id = scanner.nextInt();
                        p = inv.search(id);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid Input");
                        scanner.nextLine();
                    }

                } else if (subChoice.equals("2")) {
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    p = inv.searchByName(name);

                } else {
                    System.out.println("Invalid Input");
                }

                if (p != null) {
                    p.display();
                }
            }

            else if (choice == 6) {
                try {
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();

                    System.out.print("Enter quantity to sell: ");
                    int amount = scanner.nextInt();

                    inv.sellItem(id, amount);
                    inv.save();

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input.");
                    scanner.nextLine();
                }
            }

            else if (choice == 7) {
                try {
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();

                    System.out.print("Enter quantity to add: ");
                    int amount = scanner.nextInt();

                    inv.restockProduct(id, amount);
                    inv.save();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input.");
                    scanner.nextLine();
                }
            }

            else if (choice == 8) {
                System.out.println("Exiting...");
                break;
            }
        }
        scanner.close();
    }
}