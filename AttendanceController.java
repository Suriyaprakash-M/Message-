package com.example.attendance.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin
public class AttendanceController {

    List<Map<String, String>> records = new ArrayList<>();

    @PostMapping("/attendance")
    public String markAttendance(@RequestBody Map<String, String> data) {
        records.add(data);
        return "Attendance Saved!";
    }

    @GetMapping("/attendance")
    public List<Map<String, String>> getAttendance() {
        return records;
    }
}