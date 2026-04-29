package br.edu.ifal;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class Main {

    public static void main(String[] args) {
        final String queueName = "send-email";

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setUsername("guest");
        factory.setPassword("guest");

        Connection connection;

        try {
            connection = factory.newConnection();
            Channel channel = connection.createChannel();

            // Creating a queue
            // channel.queueDeclare(queueName, true, false, false, null);

            String message = "Hello World!";
            channel.basicPublish("", queueName, null, message.getBytes("UTF-8"));

            channel.close();
            connection.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}