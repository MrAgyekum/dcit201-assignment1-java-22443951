// Name: Agyekum Ohene Daniel | Student ID: 22443951 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0209876543", "Exam notice. ".repeat(15)));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 9pm today."));
        service.add(new EmailNotification("kofi.example.com", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
