package com.routepulse.busservice.config;

import com.routepulse.busservice.model.Bus;
import com.routepulse.busservice.model.Operator;
import com.routepulse.busservice.repository.BusRepository;
import com.routepulse.busservice.repository.OperatorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedFleet(OperatorRepository opRepo, BusRepository busRepo) {
        return args -> {
            if (opRepo.count() == 0) {
                opRepo.save(op("Orange Travels", "9000100001", "support@orangetravels.in", 4.7));
                opRepo.save(op("Morning Star Travels", "9000100002", "help@morningstar.in", 4.6));
                opRepo.save(op("APSRTC Garuda Plus", "08662570005", "care@apsrtc.gov.in", 4.5));
                opRepo.save(op("VRL Travels", "9000100004", "support@vrltravels.in", 4.4));
            }
            if (busRepo.count() == 0) {
                busRepo.save(bus("AP39TJ1122", "Orange Travels", "Volvo 9600 AC Sleeper (2+1)", 36, "WiFi,Charging,Blanket,Live GPS,Water", 4.7));
                busRepo.save(bus("TS09UB4455", "Morning Star Travels", "BharatBenz AC Sleeper (2+1)", 36, "WiFi,Charging,Reading Light,Live GPS", 4.6));
                busRepo.save(bus("AP16Z7788", "APSRTC Garuda Plus", "AC Multi-Axle Semi-Sleeper (2+2)", 40, "Charging,Water,Live GPS", 4.5));
                busRepo.save(bus("KA01AB9900", "VRL Travels", "Non-AC Sleeper (2+1)", 32, "Charging,Live GPS", 4.4));
            }
        };
    }

    private Operator op(String name, String phone, String email, double rating) {
        Operator o = new Operator();
        o.setName(name); o.setContactPhone(phone); o.setContactEmail(email); o.setRating(rating);
        return o;
    }

    private Bus bus(String num, String opName, String type, int seats, String amenities, double rating) {
        Bus b = new Bus();
        b.setBusNumber(num); b.setOperatorName(opName); b.setBusType(type);
        b.setTotalSeats(seats); b.setAmenities(amenities); b.setRating(rating);
        return b;
    }
}
