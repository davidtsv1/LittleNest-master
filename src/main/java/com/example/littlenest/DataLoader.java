package com.example.littlenest;

import com.example.littlenest.models.Listing;
import com.example.littlenest.service.ListingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ListingService listingService;

    public DataLoader(ListingService listingService) {
        this.listingService = listingService;
    }

    @Override
    public void run(String... args) {
        if (listingService.count() > 0) return;

        Listing l1 = new Listing();
        l1.setTitle("Cozy 2BR near Rutgers");
        l1.setAddress("123 College Ave, New Brunswick, NJ");
        l1.setRent(900);
        l1.setBedrooms(2);
        l1.setDescription("Bright apartment steps from campus. Hardwood floors, updated kitchen, laundry in-building.");
        l1.setContactEmail("landlord1@email.com");
        l1.setAvailableFrom("August 2025");
        l1.setPetsAllowed(false);
        l1.setSmokingAllowed(false);
        listingService.save(l1);

        Listing l2 = new Listing();
        l2.setTitle("Spacious 3BR Student House");
        l2.setAddress("45 Easton Ave, New Brunswick, NJ");
        l2.setRent(800);
        l2.setBedrooms(3);
        l2.setDescription("Large house with backyard, off-street parking, and a quiet neighborhood. Perfect for students.");
        l2.setContactEmail("landlord2@email.com");
        l2.setAvailableFrom("September 2025");
        l2.setPetsAllowed(true);
        l2.setSmokingAllowed(false);
        listingService.save(l2);

        Listing l3 = new Listing();
        l3.setTitle("Modern Studio near Busch Campus");
        l3.setAddress("88 Brett Rd, Piscataway, NJ");
        l3.setRent(1100);
        l3.setBedrooms(1);
        l3.setDescription("Newly renovated studio with in-unit washer/dryer. Close to engineering and science buildings.");
        l3.setContactEmail("landlord3@email.com");
        l3.setAvailableFrom("July 2025");
        l3.setPetsAllowed(true);
        l3.setSmokingAllowed(false);
        listingService.save(l3);

        Listing l4 = new Listing();
        l4.setTitle("4BR House — Great for Groups");
        l4.setAddress("200 Hamilton St, New Brunswick, NJ");
        l4.setRent(750);
        l4.setBedrooms(4);
        l4.setDescription("Huge 4-bedroom house ideal for friend groups. Walk to dining halls and the student center.");
        l4.setContactEmail("landlord4@email.com");
        l4.setAvailableFrom("August 2025");
        l4.setPetsAllowed(false);
        l4.setSmokingAllowed(true);
        listingService.save(l4);
    }
}
