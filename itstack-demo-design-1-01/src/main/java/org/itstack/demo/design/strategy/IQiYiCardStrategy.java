package org.itstack.demo.design.strategy;

import org.itstack.demo.design.AwardReq;
import org.itstack.demo.design.AwardRes;
import org.itstack.demo.design.card.IQiYiCardService;

/**
 * 第三方兑换卡(爱奇艺)发放策略
 */
public class IQiYiCardStrategy implements AwardStrategy {

    @Override
    public AwardRes awardToUser(AwardReq req) {
        String bindMobileNumber = queryUserPhoneNumber(req.getuId());
        IQiYiCardService iQiYiCardService = new IQiYiCardService();
        iQiYiCardService.grantToken(bindMobileNumber, req.getAwardNumber());
        return new AwardRes("0000", "发放成功");
    }

    private String queryUserPhoneNumber(String uId) {
        return "15200101232";
    }

}
