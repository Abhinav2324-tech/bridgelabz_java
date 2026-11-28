/*
 * Medium: Evaluate a whitespace-separated postfix expression containing
 * integer operands and the four basic operators. Reject malformed
 * expressions.
 */
package com.bridgelabz.java_stack_queue_hashmap;

import java.util.ArrayDeque;

public class PostfixExpressionEvaluator {
    static long evaluate(String expression) {
        var operands = new ArrayDeque<Long>();
        for (String token : expression.strip().split("\\s+")) {
            if (token.length() != 1 || "+-*/".indexOf(token.charAt(0)) < 0) {
                operands.push(Long.parseLong(token));
                continue;
            }
            if (operands.size() < 2) {
                throw new IllegalArgumentException("Missing operand");
            }
            // The first popped operand is on the right of a noncommutative operator.
            long right = operands.pop();
            long left = operands.pop();
            long result = switch (token) {
                case "+" -> Math.addExact(left, right);
                case "-" -> Math.subtractExact(left, right);
                case "*" -> Math.multiplyExact(left, right);
                default -> Math.divideExact(left, right);
            };
            operands.push(result);
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException("Expected one resulting value");
        }
        return operands.pop();
    }

    public static void main(String[] args) {
        long result = evaluate("10 2 3 * - 2 /");
        assert result == 2 && evaluate("-3 4 +") == 1;
        System.out.println(result);
    }
}
