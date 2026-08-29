package io;

import java.util.regex.Pattern;


public final class Validators {
    
    public static final Pattern DECIMAL = Pattern.compile("[-+]?\\d+(\\.\\d+)?");
private Validators() {}

    public static final Pattern AIRPORT_LINE = Pattern.compile(
        "^\\s*([^|]+?)\\s*\\|\\s*([A-Z]{3})\\s*\\|\\s*(-?\\d+(?:\\.\\d+)?)\\s*\\|\\s*(-?\\d+(?:\\.\\d+)?)\\s*$"
    );


    public static final Pattern FLIGHT_LINE = Pattern.compile(
        "^\\s*([A-Z]{3})\\s*\\|\\s*([A-Z]{3})\\s*\\|\\s*([01]\\d|2[0-3]):[0-5]\\d\\s*\\|\\s*(\\d+)\\s*$"
    );
}
