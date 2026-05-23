package DIP;

public class Main {
    public static void main(String[] args) {
        Notificacao email = new EnvioEmail();
        Notificacao sms = new EnvioSMS();
        Notificacao whatsApp = new EnvioWhatsApp();

        Notificador notificador1 = new Notificador(email);
        Notificador notificador2 = new Notificador(sms);
        Notificador notificador3 = new Notificador(whatsApp);

        notificador1.avisarCliente();
        notificador2.avisarCliente();
        notificador3.avisarCliente();
    }
}
