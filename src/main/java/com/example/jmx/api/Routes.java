package com.example.jmx.api;

public final class Routes {
  private Routes() {}

  public static final class Petstore {
    private Petstore() {}
    public static final String LOGIN          = "${__P(PETSTORE_LOGIN_PATH,)}";
    public static final String FIND_BY_STATUS = "${__P(PETSTORE_FIND_BY_STATUS_PATH,)}";
    public static final String ORDER          = "${__P(PETSTORE_ORDER_PATH,)}";
  }
}
