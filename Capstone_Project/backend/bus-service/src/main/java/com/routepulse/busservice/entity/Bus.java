package com.routepulse.busservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "buses")
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "operator_id", nullable = false)
    private Operator operator;

    @Column(name = "bus_number", nullable = false, unique = true, length = 30)
    private String busNumber;

    @Column(name = "bus_name", nullable = false, length = 140)
    private String busName;

    @Column(name = "is_ac")
    private Boolean isAc = true;

    @Column(name = "is_sleeper")
    private Boolean isSleeper = true;

    @Column(name = "is_electric")
    private Boolean isElectric = false;

    @Column(name = "women_safe")
    private Boolean womenSafe = true;

    @Column(name = "live_track")
    private Boolean liveTrack = true;

    @Column(name = "total_seats")
    private Integer totalSeats = 24;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Operator getOperator() { return operator; }
    public void setOperator(Operator operator) { this.operator = operator; }
    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
    public String getBusName() { return busName; }
    public void setBusName(String busName) { this.busName = busName; }
    public Boolean getIsAc() { return isAc; }
    public void setIsAc(Boolean isAc) { this.isAc = isAc; }
    public Boolean getIsSleeper() { return isSleeper; }
    public void setIsSleeper(Boolean isSleeper) { this.isSleeper = isSleeper; }
    public Boolean getIsElectric() { return isElectric; }
    public void setIsElectric(Boolean isElectric) { this.isElectric = isElectric; }
    public Boolean getWomenSafe() { return womenSafe; }
    public void setWomenSafe(Boolean womenSafe) { this.womenSafe = womenSafe; }
    public Boolean getLiveTrack() { return liveTrack; }
    public void setLiveTrack(Boolean liveTrack) { this.liveTrack = liveTrack; }
    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }
}
