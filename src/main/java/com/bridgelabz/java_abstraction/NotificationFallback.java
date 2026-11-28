/*
 * Medium: Define a channel-independent notification service. Try channels in
 * the supplied order and stop when one accepts the notification.
 */
package com.bridgelabz.java_abstraction;

import java.util.List;

public class NotificationFallback {
    interface Channel {
        String name();
        boolean send(String recipient, String message);
    }

    record DemoChannel(String name, boolean accepts) implements Channel {
        public boolean send(String recipient, String message) {
            return accepts && !recipient.isBlank() && !message.isBlank();
        }
    }

    static String deliver(List<Channel> channels, String recipient, String message) {
        // Fallback channels are consulted only when the earlier channel declines.
        for (Channel channel : channels) {
            if (channel.send(recipient, message)) {
                return channel.name();
            }
        }
        throw new IllegalStateException("All channels declined");
    }

    public static void main(String[] args) {
        var channels = List.<Channel>of(new DemoChannel("email", false), new DemoChannel("sms", true));
        String selected = deliver(channels, "Ira", "Your order is ready");
        assert selected.equals("sms");
        System.out.println(selected);
    }
}
