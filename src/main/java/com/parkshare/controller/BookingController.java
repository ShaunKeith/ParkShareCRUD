/*package com.parkshare.controller;

import com.parkshare.model.Booking;
import com.parkshare.model.ParkingSlot;
import com.parkshare.repository.BookingRepository;
import com.parkshare.repository.ParkingSlotRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingRepository bookings; private final ParkingSlotRepository slots;
    public BookingController(BookingRepository bookings, ParkingSlotRepository slots){ this.bookings=bookings; this.slots=slots; }

    @PostMapping public Booking create(@RequestBody Booking req){ var slot=slots.findById(req.getSlot().getId()).orElseThrow(); req.setSlot(slot); if(req.getPrice()==null) req.setPrice(slot.getPrice()); if(req.getStartTime()==null) req.setStartTime(LocalDateTime.now()); if(req.getEndTime()==null) req.setEndTime(req.getStartTime().plusHours(1)); return bookings.save(req);}
    @GetMapping public List<Booking> all(){ return bookings.findAll(); }
    @GetMapping("/by-user") public List<Booking> byUser(@RequestParam String email){ return bookings.findByUserEmail(email); }
    @GetMapping("/{id}") public Booking one(@PathVariable Long id){ return bookings.findById(id).orElseThrow(); }
    @PutMapping("/{id}") public Booking update(@PathVariable Long id, @RequestBody Booking b){ var e=bookings.findById(id).orElseThrow(); if(b.getSlot()!=null && b.getSlot().getId()!=null){ var s=slots.findById(b.getSlot().getId()).orElseThrow(); e.setSlot(s);} if(b.getUserEmail()!=null) e.setUserEmail(b.getUserEmail()); if(b.getStartTime()!=null) e.setStartTime(b.getStartTime()); if(b.getEndTime()!=null) e.setEndTime(b.getEndTime()); if(b.getPrice()!=null) e.setPrice(b.getPrice()); if(b.getStatus()!=null) e.setStatus(b.getStatus()); return bookings.save(e);}
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ bookings.deleteById(id); }
}*/

/*the new one one nam deete karanna*/
package com.parkshare.controller;

import com.parkshare.model.Booking;
import com.parkshare.model.ParkingSlot;
import com.parkshare.repository.BookingRepository;
import com.parkshare.repository.ParkingSlotRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingRepository bookings;
    private final ParkingSlotRepository slots;

    public BookingController(BookingRepository bookings, ParkingSlotRepository slots){
        this.bookings = bookings;
        this.slots = slots;
    }

    // CREATE booking → mark slot unavailable
    @Transactional
    @PostMapping
    public Booking create(@RequestBody Booking req){
        if(req.getSlot() == null || req.getSlot().getId() == null){
            throw new IllegalArgumentException("Slot id is required");
        }
        ParkingSlot slot = slots.findById(req.getSlot().getId()).orElseThrow();

        if(req.getStartTime() == null) req.setStartTime(LocalDateTime.now());
        if(req.getEndTime() == null)   req.setEndTime(req.getStartTime().plusHours(1));
        if(req.getPrice() == null)     req.setPrice(slot.getPrice());

        req.setSlot(slot);
        Booking saved = bookings.save(req);

        // mark slot unavailable
        slot.setAvailable(false);
        slots.save(slot);

        return saved;
    }

    @GetMapping public List<Booking> all(){ return bookings.findAll(); }

    @GetMapping("/by-user")
    public List<Booking> byUser(@RequestParam String email){
        return bookings.findByUserEmail(email);
    }

    @GetMapping("/{id}")
    public Booking one(@PathVariable Long id){
        return bookings.findById(id).orElseThrow();
    }

    // UPDATE booking (status, times, etc.)
    @PutMapping("/{id}")
    public Booking update(@PathVariable Long id, @RequestBody Booking b){
        Booking e = bookings.findById(id).orElseThrow();
        if(b.getUserEmail()!=null) e.setUserEmail(b.getUserEmail());
        if(b.getStartTime()!=null) e.setStartTime(b.getStartTime());
        if(b.getEndTime()!=null)   e.setEndTime(b.getEndTime());
        if(b.getPrice()!=null)     e.setPrice(b.getPrice());
        if(b.getStatus()!=null)    e.setStatus(b.getStatus());
        return bookings.save(e);
    }

    // DELETE booking → free slot again
    @Transactional
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        Booking e = bookings.findById(id).orElse(null);
        if(e != null){
            Long slotId = e.getSlot().getId();
            bookings.deleteById(id);
            slots.findById(slotId).ifPresent(s -> {
                s.setAvailable(true);
                slots.save(s);
            });
        }
    }
}

