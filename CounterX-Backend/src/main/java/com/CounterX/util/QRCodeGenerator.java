
package com.CounterX.util;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class QRCodeGenerator {

    private QRCodeGenerator() {
    }

    /**
     * Generate UPI Payment URL
     *
     * @param upiId UPI ID (example: hotel@upi)
     * @param merchantName CounterX Hotel
     * @param amount Payment Amount
     * @return UPI Payment URL
     */
    public static String generateUPIQRCode(
            String upiId,
            String merchantName,
            Double amount) {

        return "upi://pay?pa="
                + encode(upiId)
                + "&pn="
                + encode(merchantName)
                + "&am="
                + amount
                + "&cu=INR";
    }

    private static String encode(String value) {

        return URLEncoder.encode(
                value,
                StandardCharsets.UTF_8
        );
    }

}

