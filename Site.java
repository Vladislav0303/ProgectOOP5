import java.io.*;
import java.util.Scanner;


public class Site {
    private static String database = "c.txt";
    private static String communications = "Discord " + "Twitch " + "YouTube " + "Telegram " + "X" + "\n";
    Client cl = new Client();

    public Site() {

    }
    public void site() {
        System.out.println("Зареєструйтесь будь-ласка");
        registrationOnSite();
}
    public void autorizationOnSite() {
        Scanner scanner = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        System.out.print(getCommunications());
        System.out.println("Введіть ім'я: ");
        String nameClient = scanner.nextLine();
        System.out.println("Введіть пароль: ");
        String password = sc.nextLine();
        if(password.equals(cl.password)) {
            System.out.println("Ви успішно увійшли у систему!");
            Product pr = new Product();
            pr.product();
        } else {
            System.out.println("Не вірний пароль(!");
            autorizationOnSite();
        }
    }
    public void registrationOnSite() {
        Admin admin = new Admin();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть ім'я: ");
        cl.nameClient = scanner.nextLine();
        System.out.println("Введіть пароль: ");
        cl.password = scanner.nextLine();
        autorizationOnSite();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(database, true))){
            bw.write(cl.nameClient + " " + cl.password + "\n");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        setDatabase(cl.nameClient + " " + cl.password);
        if(cl.nameClient.equals(admin.NameAdmin)) {
            if(cl.password.equals(admin.getPasswordAdmin())) {
                System.out.println("Ви увійшли як Адмін");
                admin.posibilities();
            } else {
                System.out.println("Пароль не вірний");
                autorizationOnSite();
            }
        }
    }
    public static void checkdatabaseOfClients() {
        try (BufferedReader br = new BufferedReader(new FileReader(database))){
            String ln;
            while ((ln = br.readLine()) != null) {
                System.out.println(ln);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Site s = new Site();
        s.site();
    }

    public String getDatabase() {
        return database;
    }

    public void setDatabase(String database) {
        Site.database = database;
    }

    public String getCommunications() {
        return communications;
    }

    public void setCommunications(String communications) {
        Site.communications = communications;
    }
}
