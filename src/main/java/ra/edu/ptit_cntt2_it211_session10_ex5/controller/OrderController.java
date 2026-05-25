package ra.edu.ptit_cntt2_it211_session10_ex5.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session10_ex5.model.dto.request.CheckoutRequest;
import ra.edu.ptit_cntt2_it211_session10_ex5.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session10_ex5.model.entity.Order;
import ra.edu.ptit_cntt2_it211_session10_ex5.service.OrderService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/checkout")
    public ResponseEntity<ApiDataResponse<Order>> checkout(@Valid @RequestBody CheckoutRequest request) {
        log.info("Request POST /api/orders/checkout: orderCode={}, amount={}",
                request.getOrderCode(), request.getAmount());

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Checkout thành công!",
                orderService.checkout(request),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
