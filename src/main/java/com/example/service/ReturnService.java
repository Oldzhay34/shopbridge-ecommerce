package com.example.service;

import com.example.dto.AdminReturnDto;
import com.example.dto.ReturnReasonRequest;
import com.example.model.Buyer;
import com.example.model.Order;
import com.example.model.OrderProduct;
import com.example.model.Return;
import com.example.repository.BuyerRepository;
import com.example.repository.OrderRepository;
import com.example.repository.ReturnRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReturnService {

    private final ReturnRepository returnRepository;
    private final OrderRepository orderRepository;
    private final BuyerRepository buyerRepository;

    public ReturnService(
            ReturnRepository returnRepository,
            OrderRepository orderRepository,
            BuyerRepository buyerRepository
    ) {
        this.returnRepository = returnRepository;
        this.orderRepository = orderRepository;
        this.buyerRepository = buyerRepository;
    }

    public Return createReturn(ReturnReasonRequest req) {

        Buyer buyer = buyerRepository.findById(req.getUserId()).orElseThrow();
        Order order = orderRepository.findById(req.getOrderId()).orElseThrow();

        Return r = new Return();
        r.setBuyer(buyer);
        r.setOrder(order);
        r.setReason(req.getReturnReason());
        r.setStatus("REQUESTED");

        order.setStatus("RETURN");
        orderRepository.save(order);

        return returnRepository.save(r);
    }


    public List<AdminReturnDto> getAllReturnsForAdmin() {

        return returnRepository.findAllWithOrderProducts()
                .stream()
                .map(r -> {

                    AdminReturnDto dto = new AdminReturnDto();
                    dto.setId(r.getId());
                    dto.setReason(r.getReason());
                    dto.setStatus(r.getStatus());

                    dto.setBuyerName(r.getBuyer().getName());
                    dto.setBuyerEmail(r.getBuyer().getEmail());

                    Order order = r.getOrder();
                    dto.setOrderId(order.getId());

                    OrderProduct op = order.getOrderProducts().get(0);
                    dto.setProductName(op.getProduct().getName());
                    dto.setProductPicture(op.getProduct().getPicture());

                    return dto;
                })
                .toList();
    }


    @Transactional
    public Return updateReturnStatus(Long id, String status) {
        Return r = returnRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Return not found"));

        r.setStatus(status);
        return returnRepository.save(r);
    }


    public List<Return> getAllReturns() {
        return returnRepository.findAll();
    }

    public Return getReturnById(Long id) {
        return returnRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Return not found"));
    }

    public Return createReturn(Return returnRequest) {
        return returnRepository.save(returnRequest);
    }

    public Return updateReturnReason(Long id, String newReason) {
        Return r = returnRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Return not found"));

        r.setReason(newReason);
        return returnRepository.save(r);
    }

    public void deleteReturn(Long id) {
        returnRepository.deleteById(id);
    }
}
