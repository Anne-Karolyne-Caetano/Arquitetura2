package br.edu.ifal;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class RabbitConection {
    private final ConnectionFactory factory;

    public RabbitConection() {
        this.factory = new ConnectionFactory();
        this.factory.setHost("localhost");
        this.factory.setUsername("guest");
        this.factory.setPassword("guest");
    }

    public void sendEmail(String queueName, String message) {
        Connection connection;
        try{
            connection = factory.newConnection();
            Channel channel = connection.createChannel();
            channel.queueDeclare(queueName, true, false, false, null);

            channel.basicPublish("", queueName, null, message.getBytes("UTF-8"));

            channel.close();
            connection.close();

        }catch(Exception e){
            throw new RuntimeException(e);
        }

    }
}
