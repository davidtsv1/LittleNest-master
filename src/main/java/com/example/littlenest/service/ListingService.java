package com.example.littlenest.service;

import com.example.littlenest.models.Listing;
import com.example.littlenest.repository.ListingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListingService {

    private final ListingRepository listingRepository;

    public ListingService(ListingRepository listingRepository) {
        this.listingRepository = listingRepository;
    }

    public List<Listing> findAll() {
        return listingRepository.findAll();
    }

    public void save(Listing listing) {
        listingRepository.save(listing);
    }

    public long count() {
        return listingRepository.count();
    }
}
