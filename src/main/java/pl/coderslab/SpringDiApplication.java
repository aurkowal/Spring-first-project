package pl.coderslab;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import pl.coderslab.beans.*;
import pl.coderslab.config.AppConfig;

public class SpringDiApplication {
    public static void main(String[] args) {

        //zad2
        System.out.println("Zad 2-----------------------");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld helloWorld = context.getBean(HelloWorld.class);
        helloWorld.hello();

        //zad3
        System.out.println("Zad 3----------------------");
        Ship ship = context.getBean("blackPearl", Ship.class);
        ship.getCaptain().startSailing();

        //zad4
        System.out.println("Zad 4----------------------");
        ScopeSingleton singleton1 = context.getBean(ScopeSingleton.class);
        System.out.println(singleton1);
        ScopeSingleton singleton2 = context.getBean(ScopeSingleton.class);
        System.out.println(singleton2);
        System.out.println((singleton1 == singleton2) + ": ten sam obiekt\n");
        ScopePrototype prototype1 = context.getBean(ScopePrototype.class);
        System.out.println(prototype1);
        ScopePrototype prototype2 = context.getBean(ScopePrototype.class);
        System.out.println(prototype2);
        System.out.println((prototype1 == prototype2) + ": dwa różne obiekty");

        //zad5
        System.out.println("Zad 5----------------------");
        PersonService person = context.getBean(PersonService.class);
        System.out.println(person.getPersonRepo().getClass().getName());


    }
}
