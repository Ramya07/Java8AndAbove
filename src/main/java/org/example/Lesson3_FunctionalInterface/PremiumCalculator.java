package org.example.Lesson3_FunctionalInterface;


/*
Insurance premium calculation
Suppose your application supports three types of insurance:
1. Auto insurance
2. Home insurance
3. Life insurance
Each insurance type has a different premium calculation rule.

Instead of writing multiple if-else conditions, we can use a custom functional interface and Lambda expressions.
 */
@FunctionalInterface
public interface PremiumCalculator{
    double calculatePremium (double amount);
}
