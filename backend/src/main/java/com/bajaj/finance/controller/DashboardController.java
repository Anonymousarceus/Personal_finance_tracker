package com.bajaj.finance.controller;

import com.bajaj.finance.dto.DashboardResponse;
import com.bajaj.finance.model.User;
import com.bajaj.finance.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*", maxAge = 3600)
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Dashboard", description = "Dashboard and Analytics APIs")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;
    
    @Autowired
    private com.bajaj.finance.repository.UserRepository userRepository;

    @GetMapping
    @Operation(summary = "Get dashboard data", description = "Get comprehensive dashboard analytics")
    public ResponseEntity<DashboardResponse> getDashboard(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        DashboardResponse dashboard = dashboardService.getDashboardData(user);
        return ResponseEntity.ok(dashboard);
    }
}
