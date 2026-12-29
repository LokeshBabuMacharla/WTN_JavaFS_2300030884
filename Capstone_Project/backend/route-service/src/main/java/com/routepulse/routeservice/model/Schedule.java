package com.routepulse.routeservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "schedules")
public class Schedule {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String sourceCity;
    @NotBlank private String destinationCity;
    @NotBlank private String operatorName;
    @NotBlank private String busNumber;
    @NotBlank private String busType;
    @NotBlank private String departureTime;
    @NotBlank private String arrivalTime;
    @NotBlank private String duration;
    @NotNull @Min(100) private Double fare;
    private Integer totalSeats = 36;
    private Double rating = 4.6;
    private String boardingPoints;
    private String droppingPoints;
    private String amenities;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSourceCity() { return sourceCity; }
    public void setSourceCity(String sourceCity) { this.sourceCity = sourceCity; }
    public String getDestinationCity() { return destinationCity; }
    public void setDestinationCity(String destinationCity) { this.destinationCity = destinationCity; }
    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }
    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
    public String getBusType() { return busType; }
    public void setBusType(String busType) { this.busType = busType; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public Double getFare() { return fare; }
    public void setFare(Double fare) { this.fare = fare; }
    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public String getBoardingPoints() { return boardingPoints; }
    public void setBoardingPoints(String boardingPoints) { this.boardingPoints = boardingPoints; }
    public String getDroppingPoints() { return droppingPoints; }
    public void setDroppingPoints(String droppingPoints) { this.droppingPoints = droppingPoints; }
    public String getAmenities() { return amenities; }
    public void setAmenities(String amenities) { this.amenities = amenities; }
}
