package com.example.jmx.config;

/** Centralized load controls. Override via -D flags at JMX generation time. */
public final class Constants {
  private Constants() {}

  // Think time window (ms)
  public static final int THINK_MIN_MS = ip("THINK_MIN_MS", 200);
  public static final int THINK_MAX_MS = ip("THINK_MAX_MS", 600);
  public static int THINK_OFFSET_MS()      { return Math.min(THINK_MIN_MS, THINK_MAX_MS); }
  public static int THINK_RANDOM_MAX_MS()  { return Math.max(0, Math.abs(THINK_MAX_MS - THINK_MIN_MS)); }

  // Login TG
  public static final int LOGIN_USERS     = ip("LOGIN_USERS", 3);
  public static final int LOGIN_RAMP_SEC  = ip("LOGIN_RAMP_SEC", 10);
  public static final double LOGIN_HOURS  = dp("LOGIN_HOURS", 0.05);
  public static int LOGIN_HOLD_SEC()      { return h2s(LOGIN_HOURS); }

  // Dashboard TG
  public static final int DASH_USERS      = ip("DASH_USERS", 3);
  public static final int DASH_RAMP_SEC   = ip("DASH_RAMP_SEC", 10);
  public static final double DASH_HOURS   = dp("DASH_HOURS", 0.05);
  public static int DASH_HOLD_SEC()       { return h2s(DASH_HOURS); }

  // Checkout TG
  public static final int CHECKOUT_USERS  = ip("CHECKOUT_USERS", 3);
  public static final int CHECKOUT_RAMP_SEC = ip("CHECKOUT_RAMP_SEC", 10);
  public static final double CHECKOUT_HOURS = dp("CHECKOUT_HOURS", 0.05);
  public static int CHECKOUT_HOLD_SEC()   { return h2s(CHECKOUT_HOURS); }

  // Helpers
  private static int h2s(double h) { return (int) Math.max(0, Math.round(h * 3600)); }
  private static int ip(String k, int d) { return Integer.parseInt(System.getProperty(k, String.valueOf(d))); }
  private static double dp(String k, double d) { return Double.parseDouble(System.getProperty(k, String.valueOf(d))); }
}
