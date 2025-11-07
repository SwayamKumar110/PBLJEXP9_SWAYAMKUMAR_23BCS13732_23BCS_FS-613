// // Course.java
// public class Course {
//     private String name;

//     public Course() { this.name = "Mathematics"; }

//     public String getName() { return name; }
// }

// // Student.java
// public class Student {
//     private Course course;

//     public Student(Course course) { this.course = course; }

//     public void showCourse() {
//         System.out.println("Enrolled in: " + course.getName());
//     }
// }


// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;

// @Configuration
// public class AppConfig {

//     @Bean
//     public Course course() {
//         return new Course();
//     }

//     @Bean
//     public Student student() {
//         return new Student(course());
//     }
// }
// import org.springframework.context.ApplicationContext;
// import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// public class MainApp {
//     public static void main(String[] args) {
//         ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//         Student student = context.getBean(Student.class);
//         student.showCourse();
//     }
// }










// import jakarta.persistence.*;

// @Entity
// @Table(name="students")
// public class Student {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private int id;

//     @Column(name="name")
//     private String name;

//     @Column(name="email")
//     private String email;

//     public Student() {}
//     public Student(String name, String email) { this.name = name; this.email = email; }

//     // getters & setters
// }
// <!DOCTYPE hibernate-configuration PUBLIC
//         "-//Hibernate/Hibernate Configuration DTD 3.0//EN"
//         "http://hibernate.sourceforge.net/hibernate-configuration-3.0.dtd">
// <hibernate-configuration>
//     <session-factory>
//         <property name="hibernate.connection.driver_class">com.mysql.cj.jdbc.Driver</property>
//         <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/nimbus_db</property>
//         <property name="hibernate.connection.username">root</property>
//         <property name="hibernate.connection.password">password</property>
//         <property name="hibernate.dialect">org.hibernate.dialect.MySQL8Dialect</property>
//         <property name="hibernate.hbm2ddl.auto">update</property>
//         <mapping class="Student"/>
//     </session-factory>
// </hibernate-configuration>
// import org.hibernate.Session;
// import org.hibernate.SessionFactory;
// import org.hibernate.cfg.Configuration;

// public class StudentCRUD {

//     public static void main(String[] args) {
//         SessionFactory factory = new Configuration().configure("hibernate.cfg.xml")
//                 .addAnnotatedClass(Student.class).buildSessionFactory();

//         Session session = factory.getCurrentSession();

//         try {
//             // CREATE
//             Student student = new Student("Adeeb", "adeeb@example.com");
//             session.beginTransaction();
//             session.save(student);
//             session.getTransaction().commit();

//             // READ
//             session = factory.getCurrentSession();
//             session.beginTransaction();
//             Student s = session.get(Student.class, student.getId());
//             System.out.println(s.getName() + " - " + s.getEmail());
//             session.getTransaction().commit();

//             // UPDATE
//             session = factory.getCurrentSession();
//             session.beginTransaction();
//             s.setEmail("adeeb123@example.com");
//             session.getTransaction().commit();

//             // DELETE
//             session = factory.getCurrentSession();
//             session.beginTransaction();
//             session.delete(s);
//             session.getTransaction().commit();

//         } finally {
//             factory.close();
//         }
//     }
// }












// @Entity
// @Table(name="accounts")
// public class Account {
//     @Id
//     private int id;
//     private double balance;

//     // getters & setters
// }
// import org.hibernate.SessionFactory;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Repository;

// @Repository
// public class AccountDAO {

//     @Autowired
//     private SessionFactory sessionFactory;

//     public Account getAccount(int id) {
//         return sessionFactory.getCurrentSession().get(Account.class, id);
//     }

//     public void updateAccount(Account account) {
//         sessionFactory.getCurrentSession().update(account);
//     }
// }
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// @Service
// public class AccountService {

//     @Autowired
//     private AccountDAO accountDAO;

//     @Transactional
//     public void transferMoney(int fromId, int toId, double amount) {
//         Account fromAcc = accountDAO.getAccount(fromId);
//         Account toAcc = accountDAO.getAccount(toId);

//         fromAcc.setBalance(fromAcc.getBalance() - amount);
//         toAcc.setBalance(toAcc.getBalance() + amount);

//         accountDAO.updateAccount(fromAcc);
//         accountDAO.updateAccount(toAcc);

//         // Any exception here will trigger rollback
//     }
// }
// import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// public class BankingApp {
//     public static void main(String[] args) {
//         AnnotationConfigApplicationContext context = 
//             new AnnotationConfigApplicationContext(SpringConfig.class);

//         AccountService service = context.getBean(AccountService.class);
//         service.transferMoney(1, 2, 500);
//         System.out.println("Transfer Successful");
//         context.close();
//     }
// }
