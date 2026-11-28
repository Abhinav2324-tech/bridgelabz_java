/*
 * Medium: Use the State pattern to model packing, shipping, and cancellation.
 * Permit actions according to the current order state.
 */
package com.bridgelabz.java_designpatterns;

public class OrderLifecycle {
    enum State {
        PLACED {
            State pack() { return PACKED; }
            State cancel() { return CANCELLED; }
        },
        PACKED {
            State ship() { return SHIPPED; }
            State cancel() { return CANCELLED; }
        },
        SHIPPED, CANCELLED;

        State pack() { throw new IllegalStateException("Order cannot be packed"); }
        State ship() { throw new IllegalStateException("Order cannot be shipped"); }
        State cancel() { throw new IllegalStateException("Order cannot be cancelled"); }
    }

    private State state = State.PLACED;

    // Delegate the decision to the current state before replacing it.
    void pack() { state = state.pack(); }
    void ship() { state = state.ship(); }
    void cancel() { state = state.cancel(); }

    public static void main(String[] args) {
        var order = new OrderLifecycle();
        order.pack();
        order.ship();
        try {
            order.cancel();
            throw new AssertionError("Expected cancellation to fail after shipment");
        } catch (IllegalStateException expected) {
            assert order.state == State.SHIPPED;
        }
        var cancelled = new OrderLifecycle();
        cancelled.cancel();
        assert cancelled.state == State.CANCELLED;
        System.out.println(order.state);
    }
}
