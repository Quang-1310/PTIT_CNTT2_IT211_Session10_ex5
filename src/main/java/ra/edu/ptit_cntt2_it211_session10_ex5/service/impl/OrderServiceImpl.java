package ra.edu.ptit_cntt2_it211_session10_ex5.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session10_ex5.model.dto.request.CheckoutRequest;
import ra.edu.ptit_cntt2_it211_session10_ex5.model.entity.Order;
import ra.edu.ptit_cntt2_it211_session10_ex5.repository.OrderRepository;
import ra.edu.ptit_cntt2_it211_session10_ex5.service.InventoryService;
import ra.edu.ptit_cntt2_it211_session10_ex5.service.OrderService;
import ra.edu.ptit_cntt2_it211_session10_ex5.service.PaymentService;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    @Override
    public Order checkout(CheckoutRequest request) {
        log.info("Bắt đầu checkout: orderCode={}, amount={}",
                request.getOrderCode(), request.getAmount());

        Order order = createPendingOrder(request);

        paymentService.payment(request.getAmount());

        inventoryService.decreaseStock();

        order.setStatus("SUCCESS");
        Order savedOrder = orderRepository.save(order);

        log.info("Checkout thành công: orderCode={}, status={}",
                savedOrder.getOrderCode(), savedOrder.getStatus());

        return savedOrder;
    }

    @Override
    public Order createPendingOrder(CheckoutRequest request) {
        Order order = Order.builder()
                .orderCode(request.getOrderCode())
                .totalAmount(request.getAmount())
                .status("PENDING")
                .build();

        Order savedOrder = orderRepository.save(order);

        log.info("OrderService tạo đơn hàng PENDING thành công: orderCode={}, amount={}",
                savedOrder.getOrderCode(), savedOrder.getTotalAmount());

        return savedOrder;
    }
}
