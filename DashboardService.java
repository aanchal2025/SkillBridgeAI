package com.skillbridge.backend.service;

import com.skillbridge.backend.dto.DashboardResponse;

public interface DashboardService {

    DashboardResponse getDashboard(String email);

}
