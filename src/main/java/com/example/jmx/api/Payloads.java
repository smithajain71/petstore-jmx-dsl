package com.example.jmx.api;

public final class Payloads {
  private Payloads() {}

  // Full JSON body from properties; may include ${petId}
  public static final String ORDER_BODY = "${__P(ORDER_BODY_TEMPLATE,)}";
}
