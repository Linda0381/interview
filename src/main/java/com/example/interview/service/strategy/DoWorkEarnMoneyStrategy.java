package com.example.interview.service.strategy;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
@Slf4j
@Service
public class DoWorkEarnMoneyStrategy implements EarnMoneyStrategy {
    //private static final Logger log = LoggerFactory.getLogger(DoWorkEarnMoneyStrategy.class);
    private String position;

    @Override
    public void earnMoney(double amount) {
        log.info("---从事岗位:{}, 年薪:{}",position, amount);
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
