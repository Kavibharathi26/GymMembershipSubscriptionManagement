package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Attendance;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    @Autowired
    MemberRepository memberRepo;
   @GetMapping("/page/{page}/{size}")
  public ResponseEntity<List<Member>> getAttendance(@PathVariable int page,@PathVariable int size)
  {
    if(size>50)
    {
      size=50;
    }
    Pageable pageable=PageRequest.of(page,size);
    Page<Member> memberPage=memberRepo.findAll(pageable);
    return ResponseEntity.ok(memberPage.getContent());
  }

  @PostMapping
  public ResponseEntity<Member>createMember(@RequestBody Member member){
    Member saved=memberRepo.save(member);
    return ResponseEntity.status(201).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Member>getMemberById(@PathVariable Long id){
    return memberRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Member>updateMember(@PathVariable Long id,@RequestBody Member updated){
    return memberRepo.findById(id).map(member ->
    {
      member.setName(updated.getName());
      member.setEmail(updated.getEmail());
      Member saved=memberRepo.save(member);
      return ResponseEntity.ok(saved);
    }).orElse(ResponseEntity.notFound().build());
  }
 
}
