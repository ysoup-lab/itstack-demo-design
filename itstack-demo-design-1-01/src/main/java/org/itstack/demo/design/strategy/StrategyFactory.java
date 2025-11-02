package org.itstack.demo.design.strategy;

import java.util.HashMap;
import java.util.Map;

/**
 * 策略工厂
 */
public class StrategyFactory {

    private static final Map<Integer, AwardStrategy> strategyMap = new HashMap<>();

    static {
        strategyMap.put(1, new CouponStrategy());
        strategyMap.put(2, new GoodsStrategy());
        strategyMap.put(3, new IQiYiCardStrategy());
    }

    /**
     * 根据奖品类型获取对应的策略实例
     * @param awardType 奖品类型
     * @return 策略实例
     */
    public static AwardStrategy getStrategy(Integer awardType) {
        return strategyMap.get(awardType);
    }

}
