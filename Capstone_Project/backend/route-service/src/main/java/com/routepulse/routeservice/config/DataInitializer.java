package com.routepulse.routeservice.config;

import com.routepulse.routeservice.model.RouteEntity;
import com.routepulse.routeservice.model.Schedule;
import com.routepulse.routeservice.repository.RouteRepository;
import com.routepulse.routeservice.repository.ScheduleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedRoutes(RouteRepository routeRepo, ScheduleRepository schedRepo) {
        return args -> {
            if (routeRepo.count() == 0) {
                routeRepo.save(rt("Vijayawada", "Hyderabad", 275, "5h 30m"));
                routeRepo.save(rt("Hyderabad", "Bengaluru", 570, "9h 45m"));
                routeRepo.save(rt("Vijayawada", "Visakhapatnam", 350, "6h 45m"));
                routeRepo.save(rt("Hyderabad", "Chennai", 630, "11h 15m"));
            }
            if (schedRepo.count() == 0) {
                schedRepo.save(sc("Vijayawada", "Hyderabad", "Orange Travels", "AP39TJ1122", "Volvo 9600 AC Sleeper (2+1)", "22:30", "04:00", "5h 30m", 899, 36, 4.7, "Benz Circle,PNBS,Varadhi", "LB Nagar,Ameerpet,Gachibowli", "WiFi,Charging,Blanket,Live GPS,Water"));
                schedRepo.save(sc("Vijayawada", "Hyderabad", "Morning Star Travels", "TS09UB4455", "BharatBenz AC Sleeper (2+1)", "23:15", "04:45", "5h 30m", 849, 36, 4.6, "Auto Nagar,Benz Circle,PNBS", "Kothapet,SR Nagar,Madhapur", "WiFi,Charging,Reading Light,Live GPS"));
                schedRepo.save(sc("Vijayawada", "Hyderabad", "APSRTC Garuda Plus", "AP16Z7788", "AC Multi-Axle Semi-Sleeper (2+2)", "06:30", "12:15", "5h 45m", 640, 40, 4.5, "PNBS Platform 4,Ibrahimpatnam", "Dilsukhnagar,MGBS,KPHB", "Charging,Water,Live GPS"));
                schedRepo.save(sc("Hyderabad", "Bengaluru", "Orange Travels", "AP39TJ1122", "Volvo 9600 AC Sleeper (2+1)", "21:00", "06:45", "9h 45m", 1450, 36, 4.8, "Gachibowli,Ameerpet,LB Nagar", "Hebbal,Majestic,Electronic City", "WiFi,Charging,Blanket,Live GPS,Water"));
                schedRepo.save(sc("Vijayawada", "Visakhapatnam", "VRL Travels", "KA01AB9900", "AC Sleeper (2+1)", "22:00", "04:45", "6h 45m", 790, 32, 4.4, "Benz Circle,Gannavaram", "Gajuwaka,RTC Complex", "Charging,Blanket,Live GPS"));
            }
        };
    }

    private RouteEntity rt(String s, String d, int km, String dur) {
        RouteEntity r = new RouteEntity();
        r.setSourceCity(s); r.setDestinationCity(d); r.setDistanceKm(km); r.setEstimatedDuration(dur);
        return r;
    }

    private Schedule sc(String s, String d, String op, String num, String type, String dep, String arr, String dur, double fare, int seats, double rating, String bp, String dp, String am) {
        Schedule x = new Schedule();
        x.setSourceCity(s); x.setDestinationCity(d); x.setOperatorName(op); x.setBusNumber(num); x.setBusType(type);
        x.setDepartureTime(dep); x.setArrivalTime(arr); x.setDuration(dur); x.setFare(fare); x.setTotalSeats(seats);
        x.setRating(rating); x.setBoardingPoints(bp); x.setDroppingPoints(dp); x.setAmenities(am);
        return x;
    }
}
