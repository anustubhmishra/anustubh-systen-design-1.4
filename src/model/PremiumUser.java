package model;

import java.time.LocalDate;

public class PremiumUser extends User {
    private final String planType;
    private final LocalDate expiryDate;

    public PremiumUser(String userId, String name, String email, String planType, LocalDate expiryDate) {
        super(userId, name, email);
        this.planType = planType;
        this.expiryDate = expiryDate;
    }

    public String getPlanType() {
        return planType;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }
}
