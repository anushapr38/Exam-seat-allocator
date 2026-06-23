package com.inventeron.examseat.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String roomNumber;

    @Column(nullable = false)
    private Integer benches;

    @Column(nullable = false)
    private Integer seatsPerBench;

    @Column(nullable = false)
    private Integer capacity;

    @PrePersist
    @PreUpdate
    public void computeCapacity() {
        this.capacity = (benches == null ? 0 : benches) * (seatsPerBench == null ? 0 : seatsPerBench);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public Integer getBenches() { return benches; }
    public void setBenches(Integer benches) { this.benches = benches; }
    public Integer getSeatsPerBench() { return seatsPerBench; }
    public void setSeatsPerBench(Integer seatsPerBench) { this.seatsPerBench = seatsPerBench; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
}
