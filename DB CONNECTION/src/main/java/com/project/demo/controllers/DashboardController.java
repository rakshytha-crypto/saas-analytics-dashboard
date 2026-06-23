package com.project.demo.controllers;

import com.project.demo.dto.TrafficResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @GetMapping("/traffic")
    public TrafficResponse getTraffic() {

        return new TrafficResponse(
                List.of(
                        "Mon",
                        "Tue",
                        "Wed",
                        "Thu",
                        "Fri",
                        "Sat",
                        "Sun"
                ),
                List.of(
                        120,
                        180,
                        140,
                        260,
                        320,
                        230,
                        170
                )
        );
    }
}
