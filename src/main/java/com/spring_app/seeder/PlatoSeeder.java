package com.spring_app.seeder;

import com.spring_app.entidad.Plato;
import com.spring_app.repositorio.PlatoRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PlatoSeeder implements CommandLineRunner {

    private final PlatoRepositorio platoRepositorio;

    public PlatoSeeder(PlatoRepositorio platoRepositorio) {
        this.platoRepositorio = platoRepositorio;
    }

    @Override
    public void run(String... args) {

        // Evitar duplicar datos cada vez que inicia
        if (platoRepositorio.count() == 0) {

            Plato plato1 = new Plato(
                    "Arroz con pollo",
                    "Plato tradicional con arroz, pollo y verduras",
                    3.50,
                    "Almuerzo",
                    true
            );

            Plato plato2 = new Plato(
                    "Hamburguesa clásica",
                    "Hamburguesa de carne con queso y papas",
                    4.75,
                    "Comida rápida",
                    true
            );

            Plato plato3 = new Plato(
                    "Ensalada mixta",
                    "Ensalada fresca con vegetales",
                    2.80,
                    "Entrada",
                    true
            );

            platoRepositorio.save(plato1);
            platoRepositorio.save(plato2);
            platoRepositorio.save(plato3);
        }
    }
}

