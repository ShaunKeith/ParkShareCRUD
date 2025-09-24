package com.parkshare.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false) @JoinColumn(name="slot_id")
    private ParkingSlot slot;
    private String userEmail;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Double price;
    @Enumerated(EnumType.STRING)
    private Status status = Status.BOOKED;
    public enum Status { BOOKED, PAID, CANCELLED }
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public ParkingSlot getSlot(){return slot;} public void setSlot(ParkingSlot slot){this.slot=slot;}
    public String getUserEmail(){return userEmail;} public void setUserEmail(String userEmail){this.userEmail=userEmail;}
    public LocalDateTime getStartTime(){return startTime;} public void setStartTime(LocalDateTime startTime){this.startTime=startTime;}
    public LocalDateTime getEndTime(){return endTime;} public void setEndTime(LocalDateTime endTime){this.endTime=endTime;}
    public Double getPrice(){return price;} public void setPrice(Double price){this.price=price;}
    public Status getStatus(){return status;} public void setStatus(Status status){this.status=status;}
}

