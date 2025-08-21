package com.example.jmx.api;

public final class Inputs {
  private Inputs() {}

  public static final String ACCEPT_HEADER_VALUE = "${__P(ACCEPT_HEADER_VALUE,)}";

  public static final String LOGIN_USER_KEY   = "${__P(LOGIN_USER_KEY,)}";
  public static final String LOGIN_USER_VALUE = "${__P(LOGIN_USER_VALUE,)}";
  public static final String LOGIN_PASS_KEY   = "${__P(LOGIN_PASS_KEY,)}";
  public static final String LOGIN_PASS_VALUE = "${__P(LOGIN_PASS_VALUE,)}";

  public static final String PET_STATUS_KEY   = "${__P(PET_STATUS_KEY,)}";
  public static final String PET_STATUS_VALUE = "${__P(PET_STATUS_VALUE,)}";
}
