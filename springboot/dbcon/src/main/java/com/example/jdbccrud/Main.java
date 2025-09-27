package com.example.jdbccrud;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();

        // Create
        dao.addUser(new User("Banani", "banani@example.com"));
        dao.addUser(new User("Sitan", "sitan@example.com"));

        // Read
        List<User> users = dao.getAllUsers();
        System.out.println("All users:");
        for (User user : users) {
            System.out.println(user);
        }

        // Update
        if (!users.isEmpty()) {
            User first = users.get(0);
            first.setName("Banani Updated");
            first.setEmail("banani.new@example.com");
            dao.updateUser(first);
        }

        // Delete
        if (!users.isEmpty()) {
            int idToDelete = users.get(0).getId();
            dao.deleteUser(idToDelete);
        }

        // Final list
        System.out.println("After delete:");
        dao.getAllUsers().forEach(System.out::println); 


        //in roder to the program a menu driven program 
    }
}
