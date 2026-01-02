package com.carmanagement.servlet;

import com.carmanagement.dto.ErrorResponse;
import com.carmanagement.dto.FuelStatsResponse;
import com.carmanagement.service.CarService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class FuelStatsServlet extends HttpServlet {

    @Autowired
    private CarService carService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String carIdParam = request.getParameter("carId");
        ObjectMapper mapper = new ObjectMapper();

        if (carIdParam == null || carIdParam.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");
            ErrorResponse error = new ErrorResponse("carId parameter is required", HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(mapper.writeValueAsString(error));
            return;
        }

        Long carId;
        try {
            carId = Long.parseLong(carIdParam);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");
            ErrorResponse error = new ErrorResponse("Invalid carId format", HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(mapper.writeValueAsString(error));
            return;
        }

        FuelStatsResponse stats = carService.getFuelStats(carId);

        if (stats == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.setContentType("application/json");
            ErrorResponse error = new ErrorResponse("Car not found with ID: " + carId,
                    HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write(mapper.writeValueAsString(error));
            return;
        }

        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/json");
        String jsonResponse = mapper.writeValueAsString(stats);
        response.getWriter().write(jsonResponse);
    }
}