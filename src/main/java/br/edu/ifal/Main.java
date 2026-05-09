package br.edu.ifal;

public class Main {

    public static void main(String[] args) {
        final String queueName = "send-email";

        Conta conta = new Conta("Karol", 5000, 12345678);
        double valorSaque = 150.00;
        Integer senhaDigitada = 12345678;

        RabbitConection rabbitConection = new RabbitConection();

        if (!conta.validarSenha(senhaDigitada)){
            System.out.println("Senha Invalida");
            return;
        }

        if(conta.sacar(valorSaque)){
            System.out.println("Saque altorizado. Saldo atual: " + conta.getSaldo());
            String message = String.format(
                    "Notificação: O cliente %s realizou um saque de R$ %.2f. Saldo restante: R$ %.2f",
                    conta.getNomeUsuario(), valorSaque, conta.getSaldo()
            );

            try {
                rabbitConection.sendEmail(queueName, message);
                System.out.println("Evento enviado para a fila.");
            } catch (Exception e) {
                System.err.println("O saque executado.\nFalha ao enviar mensagem: " + e.getMessage());
            }

        } else {
            System.out.println("Saldo insuficiente!");
        }




        /*
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setUsername("guest");
        factory.setPassword("guest");



        Connection connection;

        try {
            connection = factory.newConnection();
            Channel channel = connection.createChannel();

            // Creating a queue
            channel.queueDeclare(queueName, true, false, false, null);

            String message = "Hello World!";
            channel.basicPublish("", queueName, null, message.getBytes("UTF-8"));

            channel.close();
            connection.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }*/

    }
}