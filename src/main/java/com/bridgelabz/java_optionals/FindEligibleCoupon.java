/*
 * Look up a coupon by code and return it only when the cart meets its
 * minimum subtotal and the coupon is still valid.
 */
package com.bridgelabz.java_optionals;

import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;

public class FindEligibleCoupon {
    record Coupon(long minimumCents, LocalDate lastValidDate) {}

    static Optional<Coupon> find(Map<String, Coupon> coupons, String code, long cents, LocalDate date) {
        // isBefore permits redemption on the last valid date itself.
        return Optional.ofNullable(coupons.get(code))
                .filter(coupon -> cents >= coupon.minimumCents())
                .filter(coupon -> !coupon.lastValidDate().isBefore(date));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var deadline = LocalDate.of(2026, 6, 30);
        var coupon = new Coupon(2500, deadline);
        var coupons = Map.of("SAVE", coupon);
        var result = find(coupons, "SAVE", 2500, deadline);
        assert result.orElseThrow().equals(coupon);
        assert find(coupons, "SAVE", 2499, deadline).isEmpty();
        assert find(coupons, "SAVE", 2500, deadline.plusDays(1)).isEmpty();
        System.out.println(result);
    }
}
