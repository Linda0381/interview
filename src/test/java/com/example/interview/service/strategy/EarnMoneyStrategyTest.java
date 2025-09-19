package com.example.interview.service.strategy;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest
class EarnMoneyStrategyTest {
    //private static final Logger log = LoggerFactory.getLogger(EarnMoneyStrategyTest.class);
    @Autowired
    private Profession profession;
    @Autowired
    private DoWorkEarnMoneyStrategy doWorkEarnMoneyStrategy;
    @Autowired
    private DoBusinessEarnMoneyStrategy doBusinessEarnMoneyStrategy;
    @Autowired
    private BeOfficialEarnMoneyStrategy beOfficialEarnMoneyStrategy;

    @Test
    public void earnMoneyTest(){
        try {
            System.out.println("策略模式测试开始 ...");
            doWorkEarnMoneyStrategy.setPosition("打工挣钱");
            profession.setEarnMoneyStrategy(doWorkEarnMoneyStrategy);
            profession.settlement(5000000.00);
            doBusinessEarnMoneyStrategy.setProduct("经商挣钱");
            profession.setEarnMoneyStrategy(doBusinessEarnMoneyStrategy);
            profession.settlement(100000000000.00);
            beOfficialEarnMoneyStrategy.setLevel("正厅级");
            profession.setEarnMoneyStrategy(beOfficialEarnMoneyStrategy);
            profession.settlement(800000.00);
        }catch (Exception e){
            System.out.println("获取挣钱方式失败"+e);
        }

    }
}