package DIP;

public class EnvioEmail implements Notificacao {
    public void enviarNotificacao(String mensagem){
        System.out.println("Email enviado: " + mensagem);
    }
}
