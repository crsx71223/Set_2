package com.onurkeskin.set_2;

public class LampTester {

    public static String runAllTests() {
        StringBuilder report = new StringBuilder();
        report.append("--- STARTING TESTS ---\n\n");

        report.append(testTurnOnAndOff()).append("\n");
        report.append(testBrightenTo10()).append("\n");
        report.append(testBrightenAbove10()).append("\n");
        report.append(testDimTo0()).append("\n");
        report.append(testReplaceBulbOff()).append("\n");
        report.append(testReplaceBulbOn()).append("\n");
        report.append(testTurnOnBurnedBulb()).append("\n\n");

        report.append("--- FINISHED TESTS ---");
        return report.toString();
    }

    private static String testTurnOnAndOff() {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        boolean onPass = lamp.isOn() && lamp.isShining() && lamp.getIntensity() == 1;
        lamp.turnOff();
        boolean offPass = !lamp.isOn() && !lamp.isShining() && lamp.getIntensity() == 0;
        return "Turn lamp on and off: " + (onPass && offPass ? "PASS" : "FAIL");
    }

    private static String testBrightenTo10() {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        for (int i = 0; i < 9; i++) { lamp.brighten(); }
        boolean pass = lamp.getIntensity() == 10 && lamp.isShining();
        return "Brighten to 10: " + (pass ? "PASS" : "FAIL");
    }

    private static String testBrightenAbove10() {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        for (int i = 0; i < 10; i++) { lamp.brighten(); }
        boolean pass = !lamp.isOn() && lamp.getIntensity() == 0 && lamp.isBulbBurned() && !lamp.isShining();
        return "Attempt to brighten above 10: " + (pass ? "PASS" : "FAIL");
    }

    private static String testDimTo0() {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        lamp.brighten();
        lamp.dim();
        lamp.dim();
        boolean pass = !lamp.isOn() && lamp.getIntensity() == 0 && !lamp.isShining();
        return "Dim to 0: " + (pass ? "PASS" : "FAIL");
    }

    private static String testReplaceBulbOff() {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        for (int i = 0; i < 10; i++) { lamp.brighten(); }
        boolean success = lamp.replaceBulb();
        boolean pass = success && !lamp.isBulbBurned();
        return "Replace bulb while lamp is off: " + (pass ? "PASS" : "FAIL");
    }

    private static String testReplaceBulbOn() {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        boolean success = lamp.replaceBulb();
        boolean pass = !success;
        return "Attempt to replace bulb while lamp is on: " + (pass ? "PASS" : "FAIL");
    }

    private static String testTurnOnBurnedBulb() {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        for (int i = 0; i < 10; i++) { lamp.brighten(); }
        lamp.turnOn();
        boolean pass = !lamp.isOn() && !lamp.isShining() && lamp.getIntensity() == 0;
        return "Turn on lamp with burned bulb: " + (pass ? "PASS" : "FAIL");
    }
}