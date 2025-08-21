package com.example.jmx;

import com.example.jmx.plans.AllInOne_Petstore_Regex;

public class GeneratePetstoreJmx {
  public static void main(String[] args) throws Exception {
    var plan = AllInOne_Petstore_Regex.build();
    java.io.File outDir = new java.io.File("generated");
    outDir.mkdirs();
    String out = "generated/petstore_all.jmx";
    plan.saveAsJmx(out);
    System.out.println("Generated: " + out);
  }
}
