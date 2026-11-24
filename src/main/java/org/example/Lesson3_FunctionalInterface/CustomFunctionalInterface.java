package org.example.Lesson3_FunctionalInterface;

public class CustomFunctionalInterface {
    static void main(String[] args) {

        // Auto insurance: 5% premium
        PremiumCalculator auto =
                amount -> amount * 0.05;

        // Home insurance: 3% premium
        PremiumCalculator home =
                amount -> amount * 0.03;

        // Life insurance: 2% premium
        PremiumCalculator life =
                amount -> amount * 0.02;

        System.out.println(auto.calculatePremium(100000));
        System.out.println(home.calculatePremium(100000));
        System.out.println(life.calculatePremium(100000));
    }
}
