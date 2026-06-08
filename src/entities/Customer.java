package entities;

public class Customer {


    int id;
    String name;
    String email;
    String password;
    String registerDate;




    Customer(int id,  String name, String email, String password, String registerDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.registerDate = registerDate;
    }

    public Customer() {
    }
}
