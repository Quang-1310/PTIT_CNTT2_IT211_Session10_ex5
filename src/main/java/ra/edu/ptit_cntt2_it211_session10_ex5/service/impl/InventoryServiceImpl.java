package ra.edu.ptit_cntt2_it211_session10_ex5.service.impl;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session10_ex5.service.InventoryService;

@Service
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    @Override
    public void decreaseStock() {
        log.info("InventoryService bắt đầu trừ kho");

        throw new RuntimeException("Inventory Update Failed");
    }
}
