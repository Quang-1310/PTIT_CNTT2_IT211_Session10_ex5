package ra.edu.ptit_cntt2_it211_session10_ex5.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session10_ex5.service.PaymentService;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    @Override
    public void payment(Double amount) {
        log.info("PaymentService thanh toán thành công: amount={}", amount);
    }
}