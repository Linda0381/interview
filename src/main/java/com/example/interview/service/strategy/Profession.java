package com.example.interview.service.strategy;

import org.springframework.stereotype.Service;

@Service
public class Profession {
    private String work;

    private EarnMoneyStrategy earnMoneyStrategy;

    public void setEarnMoneyStrategy(EarnMoneyStrategy earnMoneyStrategy){
        this.earnMoneyStrategy = earnMoneyStrategy;
    }

    public void settlement(double amount) throws IllegalAccessException {
        if(this.earnMoneyStrategy == null){
            throw new IllegalAccessException("请选择挣钱方式!");
        }
        earnMoneyStrategy.earnMoney(amount);
    }
}
