/*
 * Hard: Compose a pipeline of functions whose input and output types change
 * at every step. Support contravariant inputs and covariant outputs while
 * preserving the declared checked exception type across all composed stages.
 */
package com.bridgelabz.java_generics;

import java.io.IOException;

public class CheckedPipeline {
    @FunctionalInterface
    public interface Stage<I, O, E extends Exception> {
        O apply(I input) throws E;

        default <N> Stage<I, N, E> then(Stage<? super O, ? extends N, ? extends E> next) {
            // The next stage runs only after this stage produces a value.
            return input -> next.apply(apply(input));
        }
    }

    private static Integer readPort(String input) throws IOException {
        // Parse int using the supplied values.
        try {
            int port = Integer.parseInt(input);
            if (port < 1 || port > 65535) {
                throw new IOException("Port is outside the valid range: " + port);
            }
            return port;
        } catch (NumberFormatException cause) {
            // Keep the original parsing failure available to the caller.
            throw new IOException("Port must be an integer: " + input, cause);
        }
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Stage<String, String, IOException> trim = String::trim;
        Stage<Number, StringBuilder, IOException> address = port -> new StringBuilder("localhost:").append(port);
        Stage<String, CharSequence, IOException> endpoint = trim.then(CheckedPipeline::readPort).then(address);

        CharSequence result = endpoint.apply(" 8080 ");
        assert result.toString().equals("localhost:8080");
        try {
            endpoint.apply(" invalid ");
            throw new AssertionError("Expected an IOException from the port parser");
        } catch (IOException expected) {
            // Handle file or stream errors raised by the preceding operation.
            assert expected.getCause() instanceof NumberFormatException;
        }
        System.out.println(result);
    }
}
