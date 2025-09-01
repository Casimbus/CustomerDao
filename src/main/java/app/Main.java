package app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(AppConfig.class);
        CustomerDao dao = context.getBean(CustomerDao.class);
        FullName fullName = new FullName("Nina", "Alexandrovna", "Bulba");
        Customer customer = new Customer(0, fullName, "nina@gmail.com", "123-45-6789");
        dao.addCustomer(customer);

        dao.getCustomers().forEach(c ->
                System.out.println(c.getId() + " " + c.getFullName().getFirstName())
        );
    }
}