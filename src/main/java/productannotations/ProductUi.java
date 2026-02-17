package productannotations;

//import ProductManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;
import productxml.ProductManager;

import java.util.*;


public class ProductUi {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(MyConfigFile.class);

       ProductManagerDao productmanager =  context.getBean( ProductService.class);


        Scanner sc = new Scanner(System.in);
        int op;

        System.out.println("1.Sort by cost Ascending\n" +
                "2.Sort by cost Descending\n" +
                "3.Sort by rating Descending\n" +
                "4.Filter by name\n" +
                "5.Filter by brand\n" +
                "6.Add product\n" +
                "7.Display all\n" +
                "8.Delete by id\n" +
                "9.Range of cost\n" +
                "0.Exit");
        do {
            op = sc.nextInt();
            switch (op) {

                    case 1:
                        printList(productmanager.sortByCostAsc());
                        break;

                    case 2:
                        printList(productmanager.sortByCostDesc());
                        break;

                    case 3:
                        printList(productmanager.sortByRatingDesc());
                        break;

                    case 4:
                        sc.nextLine();
                        System.out.println("Enter the name to filter:");
                        String name = sc.nextLine();
                        printList(productmanager.findByName(name));
                        break;

                    case 5:
                        sc.nextLine();
                        System.out.println("Enter the brand to filter:");
                        String brand = sc.nextLine();
                        printList(productmanager.findByBrand(brand));
                        break;

                    case 6:
                        System.out.println("Enter product details:");
                             sc.nextLine();
                        String pname = sc.nextLine();
                        double cost = sc.nextDouble();
                        sc.nextLine();
                        String brand1 = sc.nextLine();
                        String category = sc.nextLine();
                        double rating = sc.nextDouble();
                        double discount = sc.nextDouble();

                        ProductEntity p = new ProductEntity(pname, cost, brand1, category, rating, discount);
                        productmanager.save(p);
                        System.out.println("Product added successfully");
                        break;

                    case 7:
                        printList(productmanager.findAll());
                        break;

                    case 8:
                        System.out.println("Enter id to delete:");
                        int deleteId = sc.nextInt();
                        productmanager.deleteById(deleteId);
                        System.out.println("Delete operation completed");
                        break;

                    case 9:
                        System.out.println("Enter min and max range:");
                        int min = sc.nextInt();
                        int max = sc.nextInt();
                        printList(productmanager.costBetween(min, max));
                        break;

                    case 0:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid option");
                }


            } while (op != 0);

    }

    private static void printList(List<ProductEntity> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Not Present");
        } else {
            list.forEach(System.out::println);
        }
    }

}

