package hiber;

import hiber.config.AppConfig;
import hiber.model.User;
import hiber.model.Car;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      User user1 = new User("User1", "Lastname1", "user1@mail.ru");
      User user2 = new User("User2", "Lastname2", "user2@mail.ru");
      User user3 = new User("User2", "Lastname2", "user2@mail.ru");
      User user4 = new User("User2", "Lastname2", "user2@mail.ru");

      Car car1 = new Car ("model1", 1);
      Car car2 = new Car ("model2", 2);
      Car car3 = new Car ("model3", 3);
      Car car4 = new Car ("model4", 4);

      user1.setEmpCar(car1);
      user2.setEmpCar(car2);
      user3.setEmpCar(car3);
      user4.setEmpCar(car4);
//      userService.add(user1.setEmpCar(car1));
      userService.add(user1);
      userService.add(user2);
      userService.add(user3);
      userService.add(user4);

      List<User> users = userService.listUsers();
      for (User user : users) {
         System.out.println("Id = "+user.getId());
         System.out.println("First Name = "+user.getFirstName());
         System.out.println("Last Name = "+user.getLastName());
         System.out.println("Email = "+user.getEmail());
         System.out.println();
      }

      Scanner sc = new Scanner(System.in);
      System.out.println("Введите серию");
      int seria = sc.nextInt();
      sc.nextLine();
      System.out.println("Введите модель");
      String model = sc.nextLine();
      User user = userService.getUserByCar(model,seria);
      System.out.println(user);

      context.close();
   }
}
