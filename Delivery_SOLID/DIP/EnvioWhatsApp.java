package DIP;

public class EnvioWhatsApp implements Notificacao {
    public void enviarNotificacao(String mensagem){
        System.out.println("WhatsApp enviado: " + mensagem);
    }
}
