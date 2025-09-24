/*package com.parkshare.controller;

import com.parkshare.model.ParkingSlot;
import com.parkshare.repository.ParkingSlotRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class ParkingSlotController {
    private final ParkingSlotRepository repository;
    public ParkingSlotController(ParkingSlotRepository repository){ this.repository=repository; }

    @PostMapping public ParkingSlot create(@RequestBody ParkingSlot slot){ if(slot.getPrice()==null)slot.setPrice(0.0); return repository.save(slot); }
    @GetMapping public List<ParkingSlot> all(){ return repository.findAll(); }
    @GetMapping("/{id}") public ParkingSlot one(@PathVariable Long id){ return repository.findById(id).orElseThrow(); }
    @PutMapping("/{id}") public ParkingSlot update(@PathVariable Long id,@RequestBody ParkingSlot s){ var slot=repository.findById(id).orElseThrow(); slot.setLocation(s.getLocation()); slot.setSize(s.getSize()); slot.setAvailable(s.isAvailable()); slot.setPrice(s.getPrice()); return repository.save(slot);}
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repository.deleteById(id); }
}*/

/*new code one nam meka delete karanna*/
package com.parkshare.controller;

import com.parkshare.model.ParkingSlot;
import com.parkshare.repository.ParkingSlotRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class ParkingSlotController {
    private final ParkingSlotRepository repository;
    public ParkingSlotController(ParkingSlotRepository repository){ this.repository = repository; }

    @PostMapping
    public ParkingSlot create(@RequestBody ParkingSlot slot){
        if (slot.getPrice() == null) slot.setPrice(0.0);
        slot.setAvailable(true);
        return repository.save(slot);
    }

    // GET all slots or only available ones
    @GetMapping
    public List<ParkingSlot> all(@RequestParam(value="onlyAvailable", required=false) Boolean onlyAvailable){
        List<ParkingSlot> all = repository.findAll();
        if(Boolean.TRUE.equals(onlyAvailable)){
            return all.stream().filter(ParkingSlot::isAvailable).toList();
        }
        return all;
    }

    @GetMapping("/{id}")
    public ParkingSlot one(@PathVariable Long id){ return repository.findById(id).orElseThrow(); }

    @PutMapping("/{id}")
    public ParkingSlot update(@PathVariable Long id, @RequestBody ParkingSlot s){
        ParkingSlot slot = repository.findById(id).orElseThrow();
        slot.setLocation(s.getLocation());
        slot.setSize(s.getSize());
        slot.setAvailable(s.isAvailable());
        slot.setPrice(s.getPrice());
        return repository.save(slot);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ repository.deleteById(id); }
}

