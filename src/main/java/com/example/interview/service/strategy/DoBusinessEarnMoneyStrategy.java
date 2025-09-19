package com.example.interview.service.strategy;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
@Slf4j
@Service
public class DoBusinessEarnMoneyStrategy implements EarnMoneyStrategy {
    //private static final Logger log = LoggerFactory.getLogger(DoBusinessEarnMoneyStrategy.class);
    private String product;
    @Override
    public void earnMoney(double amount) {
        log.info("销售产品:{}, 盈利:{}", product, amount);
    }

    public String getProduct() {
        return this.product;
    }

    public void setProduct(String product) {
        this.product = product;
    }
}
