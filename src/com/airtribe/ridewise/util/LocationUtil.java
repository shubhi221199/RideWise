package com.airtribe.ridewise.util;

public class LocationUtil {

    private LocationUtil() {
    }

    public static double calculateDistance(
            double source,
            double destination) {

        return Math.abs(source - destination);
    }
}