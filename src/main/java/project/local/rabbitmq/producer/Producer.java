package project.local.rabbitmq.producer;


public interface Producer {
    void send(Object event);
}
