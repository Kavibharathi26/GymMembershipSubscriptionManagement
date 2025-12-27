package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Attendance;
import com.examly.springapp.repository.AttendanceRepository;


@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
  @Autowired
  private AttendanceRepository attendanceRepo;
  @GetMapping
  public ResponseEntity<List<Attendance>> getAttendance(@PathVariable int page,@PathVariable int size)
  {
    if(size>50)
    {
      size=50;
    }
    Pageable pageable=PageRequest.of(page,size);
    Page<Attendance> attendancePage=attendanceRepo.findAll(pageable);
    return ResponseEntity.ok(attendancePage.getContent());
  }


}
