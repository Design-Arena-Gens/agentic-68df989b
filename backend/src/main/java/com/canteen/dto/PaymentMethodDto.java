package com.canteen.dto;

import com.canteen.entity.enums.PaymentStatus;

public class PaymentMethodDto {

    private Long id;
    private String provider;
    private String externalId;
    private PaymentStatus verificationStatus;
    private String lastFour;
    private String brand;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public PaymentStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(PaymentStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public String getLastFour() {
        return lastFour;
    }

    public void setLastFour(String lastFour) {
        this.lastFour = lastFour;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
}
