package mk.ukim.finki.wp.lab.bootstrap;


import jakarta.annotation.PostConstruct;
import lombok.extern.apachecommons.CommonsLog;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Chef> chefs = new ArrayList<>(5);
    public static List<Dish> dishes = new ArrayList<>(5);

    @PostConstruct
    public static void init() {
        Dish d1 = new Dish("d1", "Pasta Carbonara", "Italian", 25);
        Dish d2 = new Dish("d2", "Sushi", "Japanese", 40);
        Dish d3 = new Dish("d3", "Tacos", "Mexican", 20);
        Dish d4 = new Dish("d4", "Moussaka", "Greek", 60);
        Dish d5 = new Dish("d5", "Curry", "Indian", 45);

        dishes.add(d1);
        dishes.add(d2);
        dishes.add(d3);
        dishes.add(d4);
        dishes.add(d5);
    }
}
