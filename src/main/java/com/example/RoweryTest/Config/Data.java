package com.example.rowerytest.config;

import com.example.rowerytest.model.BikeStatus;
import com.example.rowerytest.model.Rowery;
import com.example.rowerytest.model.TypRowerow;
import com.example.rowerytest.service.RoweryService;
import com.example.rowerytest.service.UserService;
import com.example.rowerytest.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Profile("demo")
public class Data implements CommandLineRunner {
    private final RoweryService rowery;
    private final UserService user;

    public Data(RoweryService rowery, UserService customer) {
        this.rowery = rowery;
        this.user = customer;
    }

    @Override
    public void run(String... args) {
        if (rowery.getAllRowery().isEmpty()) {
            Rowery miejskibike = new Rowery();
            miejskibike.setId(miejskibike.getId());
            miejskibike.setTypRowerow(TypRowerow.MIEJSKI);
            miejskibike.setBikeStatus(BikeStatus.AVAILABLE);
            miejskibike.setPricePerHour(new BigDecimal("20.00"));
            rowery.addRowery(miejskibike);

            Rowery sportowybike = new Rowery();
            sportowybike.setId(sportowybike.getId());
            sportowybike.setTypRowerow(TypRowerow.SPORTOWY);
            sportowybike.setBikeStatus(BikeStatus.AVAILABLE);
            sportowybike.setPricePerHour(new BigDecimal("30.00"));
            rowery.addRowery(sportowybike);

            Rowery gornybike = new Rowery();
            gornybike.setId(gornybike.getId());
            gornybike.setTypRowerow(TypRowerow.GORNY);
            gornybike.setBikeStatus(BikeStatus.AVAILABLE);
            gornybike.setPricePerHour(new BigDecimal("25.00"));
            rowery.addRowery(gornybike);
        }
        if(user.getAllUsers().isEmpty()){
            User marta = new User();
            marta.setId(marta.getId());
            marta.setUsername("MartaSSK");
            marta.setFirstName("Marta");
            marta.setLastName("Cipienka");
            marta.setEmail("marcipenka@gmail.com");
            user.addUser(marta);

            User ihor = new User();
            ihor.setId(ihor.getId());
            ihor.setUsername("IhorTV");
            ihor.setFirstName("Ihor");
            ihor.setLastName("Bogdanow");
            ihor.setEmail("ihorbog@gmail.com");
            user.addUser(ihor);

            User ivan = new User();
            ivan.setId(ivan.getId());
            ivan.setUsername("drugalechek");
            ivan.setFirstName("Ivan");
            ivan.setLastName("Obol");
            ivan.setEmail("obol.ivan06@gmail.com");
            user.addUser(ivan);
        }

    }


    }

