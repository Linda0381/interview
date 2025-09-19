package com.example.interview.service.strategy;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
@Slf4j
@Service
public class BeOfficialEarnMoneyStrategy implements EarnMoneyStrategy {
    //private static final Logger log = LoggerFactory.getLogger(BeOfficialEarnMoneyStrategy.class);
    private String level;
    @Override
    public void earnMoney(double amount) {
        log.info("职位级别:{}, 收入:{}", level, amount);
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
