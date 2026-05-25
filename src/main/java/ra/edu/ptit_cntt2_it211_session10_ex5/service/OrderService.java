package ra.edu.ptit_cntt2_it211_session10_ex5.service;

import ra.edu.ptit_cntt2_it211_session10_ex5.model.dto.request.CheckoutRequest;
import ra.edu.ptit_cntt2_it211_session10_ex5.model.entity.Order;

public interface OrderService {
    Order checkout(CheckoutRequest request);

    Order createPendingOrder(CheckoutRequest request);
}
