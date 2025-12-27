package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @Autowired
    private MembershipTypeRepository membershipTypeRepo;

     @PostMapping
     public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType type) {
         MembershipType saved = membershipTypeRepo.save(type);
         return ResponseEntity.status(201).body(saved);
     }

     @PutMapping("/{id}")
     public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id,@RequestBody MembershipType updated) {
         return membershipTypeRepo.findById(id).map(type -> {
             type.setTypeName(updated.getTypeName());
             type.setPrice(updated.getPrice());
             type.setDurationInMonths(updated.getDurationInMonths());
             MembershipType saved = membershipTypeRepo.save(type);
             return ResponseEntity.ok(saved);
         }).orElse(ResponseEntity.notFound().build());
     }

     @GetMapping
     public ResponseEntity<List<MembershipType>> getAllMembershipTypes() {
       return ResponseEntity.ok(membershipTypeRepo.findAll());
    }

     @GetMapping("/{id}")
     public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
         return membershipTypeRepo.findById(id)
                 .map(ResponseEntity::ok)
                 .orElse(ResponseEntity.notFound().build());
     }

    @GetMapping("/name/{typeName}")
    public ResponseEntity<?>getByName(@PathVariable String typeName){
        List<MembershipType>list=membershipTypeRepo.findByTypeName(typeName);
        if(list.isEmpty()){
            return ResponseEntity.status(204).body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/price")
    public ResponseEntity<?>getByPriceRange(@RequestParam double min,@RequestParam double max){
        List<MembershipType>list=membershipTypeRepo.findByPriceRange(min,max);
        if(list.isEmpty()){
            return ResponseEntity.status(204).body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/duration-greater/{months}")
    public ResponseEntity<?>getByDurationGreater(@PathVariable int months){
        List<MembershipType>list=membershipTypeRepo.findByDurationGreaterThan(months);
        if(list.isEmpty()){
            return ResponseEntity.status(204).body("No membership types found with duration greater than "+months);
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/price-less/{price}")
    public ResponseEntity<?>getByPriceLessThan(@PathVariable double price){
        List<MembershipType>list=membershipTypeRepo.findByPriceLessThan(price);
        if(list.isEmpty()){
            return ResponseEntity.status(204).body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }


}
