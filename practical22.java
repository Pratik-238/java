// Implement a simple Java application using Spring Framework that demonstrates 
// Dependency Injection (DI) using constructor injection. 
// Instructions: 
// 1.	Create an interface MessageService with a method sendMessage(). 
// 2.	Create a class EmailService implementing MessageService that prints "Email message sent". 
// 3.	Create a class SMSService implementing MessageService that prints "SMS message sent". 
// 4.	Create a class MessageProcessor that depends on MessageService for sending messages. 
// 5.	Configure Spring to inject EmailService into MessageProcessor using constructor injection. 
// 6.	Test the application by creating an instance of MessageProcessor in main method and invoking sendMessage(). 

EmailService.java

public class practical22 implements MessageService {
    @Override
    public void sendMessage() {
        System.out.println("Email message sent");
    }
}

MainApp.java

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        MessageProcessor processor = (MessageProcessor) context.getBean("messageProcessor");
        processor.processMessage();
    }
}MessageProcessor.java

public class MessageProcessor {
    private MessageService messageService;

    // Constructor injection
    public MessageProcessor(MessageService messageService) {
        this.messageService = messageService;
    }

    public void processMessage() {
        messageService.sendMessage();
    }
}

MessageService.java

public interface MessageService {
    void sendMessage();
}SMSService.java

public class SMSService implements MessageService {
    @Override
    public void sendMessage() {
        System.out.println("SMS message sent");
    }
}

Beans.xml<?xml version="1.0"encoding="UTF-8"?><beans xmlns="http://www.springframework.org/schema/beans"xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"xsi:schemaLocation=" http:// www.springframework.org/schema/beans
// https://www.springframework.org/schema/beans/spring-beans.xsd">

<
bean id = "emailService"class="EmailService"/>

<bean id="messageProcessor"class="MessageProcessor"><constructor-arg ref="emailService"/> 
    </bean> 
 
</beans>
