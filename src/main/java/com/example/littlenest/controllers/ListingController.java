package com.example.littlenest.controllers;

import com.example.littlenest.models.Listing;
import com.example.littlenest.service.ListingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/listings")
public class ListingController {

    private final ListingService listingService;

    public ListingController(ListingService listingService) {
        this.listingService = listingService;
    }

    @GetMapping
    public String listings(Model model) {
        List<Listing> listings = listingService.findAll();
        model.addAttribute("listings", listings);
        return "listings";
    }
}
