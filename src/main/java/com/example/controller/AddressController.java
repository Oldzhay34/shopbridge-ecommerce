package com.example.controller;

import com.example.dto.AddressRequest;
import com.example.model.Address;
import com.example.model.Buyer;
import com.example.repository.AddressRepository;
import com.example.repository.BuyerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@CrossOrigin("*")
public class AddressController {

    private final AddressRepository addressRepo;
    private final BuyerRepository buyerRepo;

    public AddressController(AddressRepository addressRepo,
                             BuyerRepository buyerRepo) {
        this.addressRepo = addressRepo;
        this.buyerRepo = buyerRepo;
    }

    @PostMapping
    public ResponseEntity<?> createAddress(@RequestBody AddressRequest req) {

        Buyer buyer = buyerRepo.findById(req.getBuyerId())
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        Address address = new Address();
        address.setCountry(req.getCountry());
        address.setProvince(req.getProvince());
        address.setDistrict(req.getDistrict());
        address.setNeighborhood(req.getNeighborhood());
        address.setStreet(req.getStreet());
        address.setHouseNumber(req.getHouseNumber());
        address.setApartmentNumber(req.getApartmentNumber());

        address.setBuyer(buyer);
        buyer.getAddresses().add(address);

        addressRepo.save(address);

        return ResponseEntity.ok().build();
    }


    @GetMapping("/buyer/{buyerId}")
    public List<Address> getBuyerAddresses(@PathVariable Long buyerId) {
        return addressRepo.findByBuyer_Id(buyerId);
    }
}
