package org.itstack.demo.design.strategy;

import org.itstack.demo.design.AwardReq;
import org.itstack.demo.design.AwardRes;
import org.itstack.demo.design.coupon.CouponResult;
import org.itstack.demo.design.coupon.CouponService;

/**
 * 优惠券发放策略
 */
public class CouponStrategy implements AwardStrategy {

    @Override
    public AwardRes awardToUser(AwardReq req) {
        CouponService couponService = new CouponService();
        CouponResult couponResult = couponService.sendCoupon(req.getuId(), req.getAwardNumber(), req.getBizId());
        if ("0000".equals(couponResult.getCode())) {
            return new AwardRes("0000", "发放成功");
        } else {
            return new AwardRes("0001", couponResult.getInfo());
        }
    }

}
