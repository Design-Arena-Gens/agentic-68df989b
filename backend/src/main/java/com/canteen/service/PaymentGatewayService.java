package com.canteen.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;

@Service
public class PaymentGatewayService {

    private final boolean stripeEnabled;

    public PaymentGatewayService(@Value("${stripe.secret-key}") String apiKey) {
        this.stripeEnabled = apiKey != null && !apiKey.equalsIgnoreCase("test");
        if (stripeEnabled) {
            Stripe.apiKey = apiKey;
        }
    }

    public String createPaymentIntent(BigDecimal amount, String currency, String customerReference) {
        if (!stripeEnabled) {
            return "pi_" + UUID.randomUUID();
        }
        try {
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(amount.movePointRight(2).longValue())
                    .setCurrency(currency)
                    .putAllMetadata(mockMetadata(customerReference))
                    .setAutomaticPaymentMethods(
                            PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                                    .setEnabled(true)
                                    .build()
                    )
                    .build();
            PaymentIntent paymentIntent = PaymentIntent.create(params);
            return paymentIntent.getId();
        } catch (StripeException e) {
            throw new IllegalStateException("Failed to create payment intent", e);
        }
    }

    private Map<String, String> mockMetadata(String customerReference) {
        Map<String, String> metadata = new HashMap<>();
        metadata.put("customer_reference", customerReference);
        return metadata;
    }
}
