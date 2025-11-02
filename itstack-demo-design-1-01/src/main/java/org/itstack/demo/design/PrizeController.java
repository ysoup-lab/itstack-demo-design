package org.itstack.demo.design;

import com.alibaba.fastjson.JSON;
import org.itstack.demo.design.strategy.AwardStrategy;
import org.itstack.demo.design.strategy.StrategyFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 模拟发奖服务
 */
public class PrizeController {

    private Logger logger = LoggerFactory.getLogger(PrizeController.class);

    public AwardRes awardToUser(AwardReq req) {
        String reqJson = JSON.toJSONString(req);
        AwardRes awardRes = null;
        try {
            logger.info("奖品发放开始{}。req:{}", req.getuId(), reqJson);
            // 根据奖品类型获取对应的策略实例
            AwardStrategy strategy = StrategyFactory.getStrategy(req.getAwardType());
            // 调用策略的发奖方法
            awardRes = strategy.awardToUser(req);
            logger.info("奖品发放完成{}。", req.getuId());
        } catch (Exception e) {
            logger.error("奖品发放失败{}。req:{}", req.getuId(), reqJson, e);
            awardRes = new AwardRes("0001", e.getMessage());
        }

        return awardRes;
    }

}
