package view;

import model.*;

public class Main {

    public static void main(String[] args) {

        
        Notifier email = new EmailSender();
        Notifier sms = new SMSSender();
        Notifier whatsapp = new WhatsAppSender();

        
        NotificationService service = new NotificationService(whatsapp);

        service.notifyUser("Seu código de acesso é @eac82");
    }
}
