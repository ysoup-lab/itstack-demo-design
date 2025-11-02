package org.itstack.demo.design.strategy;

import org.itstack.demo.design.AwardReq;
import org.itstack.demo.design.AwardRes;

/**
 * 奖品发放策略接口
 */
public interface AwardStrategy {

    /**
     * 发放奖品
     * @param req 奖品发放请求
     * @return 奖品发放结果
     */
    AwardRes awardToUser(AwardReq req);

}
