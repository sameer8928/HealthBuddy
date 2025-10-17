package com.example.healthbuddy;

public class OnboardingItem {
    private final int image;
    private final String text;

    public OnboardingItem(int image, String text) {
        this.image = image;
        this.text = text;
    }

    public int getImage() {
        return image;
    }

    public String getText() {
        return text;
    }
}

