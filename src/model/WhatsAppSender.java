package model;

public class WhatsAppSender implements Notifier {

    @Override
    public void send(String message) {
        System.out.println(String.format("Nova mensagem via WhatsApp \n%s\n", message));
    }
}
