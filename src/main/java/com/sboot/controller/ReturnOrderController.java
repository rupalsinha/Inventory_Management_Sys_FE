package com.sboot.controller;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.jaxb.SpringDataJaxb.PageRequestDto;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.sboot.dto.ReturnRequestDto;
import com.sboot.service.ReturnOrderService;
 

@CrossOrigin(origins ="http://localhost:4200")
@RestController
@RequestMapping("/api/procurement/returns")
public class ReturnOrderController {
 
    @Autowired
    private ReturnOrderService returnOrderService;
 
    @PostMapping
    public ResponseEntity<?> submitReturn(@RequestBody ReturnRequestDto request) {

        return returnOrderService.createReturn(request.getReturnOrder(), request.getItems());

    }

    @PostMapping("/approve/{returnOrderId}")
    public ResponseEntity<?> approveReturn(@PathVariable Long returnOrderId) {

        return returnOrderService.approveReturn(returnOrderId);

    }
 
}
 
 