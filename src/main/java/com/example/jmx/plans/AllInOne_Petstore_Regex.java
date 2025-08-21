package com.example.jmx.plans;

import static us.abstracta.jmeter.javadsl.JmeterDsl.*;

import com.example.jmx.api.BaseUrls;
import com.example.jmx.api.Inputs;
import com.example.jmx.api.Payloads;
import com.example.jmx.api.Routes;
import com.example.jmx.config.Constants;

import com.example.jmx.api.*;
import com.example.jmx.config.Constants;
import java.time.Duration;
import org.apache.http.entity.ContentType;

import us.abstracta.jmeter.javadsl.core.DslTestPlan;
import us.abstracta.jmeter.javadsl.core.assertions.DslResponseAssertion.TargetField;
import us.abstracta.jmeter.javadsl.core.threadgroups.DslThreadGroup;

public class AllInOne_Petstore_Regex {

  public static DslTestPlan build() {

    // TG 1: Login
    DslThreadGroup login = threadGroup("TG - Login (Petstore)")
            .rampToAndHold(
                    Constants.LOGIN_USERS,
                    Duration.ofSeconds(Constants.LOGIN_RAMP_SEC),
                    Duration.ofSeconds(Constants.LOGIN_HOLD_SEC()))
            .children(
                    httpDefaults().url(BaseUrls.PETSTORE),

                    // think-time as Durations
                    uniformRandomTimer(
                            Duration.ofMillis(Constants.THINK_OFFSET_MS()),
                            Duration.ofMillis(Constants.THINK_RANDOM_MAX_MS())),

                    httpHeaders().header("Accept", Inputs.ACCEPT_HEADER_VALUE),

                    httpSampler("GET login",Routes.Petstore.LOGIN)
                            .method("GET")
                            .param(Inputs.LOGIN_USER_KEY, Inputs.LOGIN_USER_VALUE)
                            .param(Inputs.LOGIN_PASS_KEY, Inputs.LOGIN_PASS_VALUE)
                            .children(
                                    // property-driven response-code check (JMeter resolves ${__P(...)})
                                    responseAssertion().
                                            fieldToTest(TargetField.RESPONSE_CODE).
                                            matchesRegexes("${__P(RESP_CODE_REGEX,2\\d\\d)}"),
                                    // capture session id
                                    regexExtractor("sessionId", "${__P(SESSION_REGEX,)}")
                                            .template("$1")
                                            .matchNumber(1)
                            ),

                    // carry session (if your env uses it)
                    httpHeaders().header("X-Session", "${sessionId}")
            );

    // TG 2: Dashboard
    DslThreadGroup dashboard = threadGroup("TG - Dashboard (Petstore)")
            .rampToAndHold(
                    Constants.DASH_USERS,
                    Duration.ofSeconds(Constants.DASH_RAMP_SEC),
                    Duration.ofSeconds(Constants.DASH_HOLD_SEC()))
            .children(
                    httpDefaults().url(BaseUrls.PETSTORE),
                    uniformRandomTimer(
                            Duration.ofMillis(Constants.THINK_OFFSET_MS()),
                            Duration.ofMillis(Constants.THINK_RANDOM_MAX_MS())),
                    httpHeaders().header("Accept", Inputs.ACCEPT_HEADER_VALUE),

                    httpSampler("GET pets by status",Routes.Petstore.FIND_BY_STATUS)
                            .method("GET")
                            .param(Inputs.PET_STATUS_KEY, Inputs.PET_STATUS_VALUE)
                            .children(
                                    responseAssertion()
                                            .fieldToTest(TargetField.RESPONSE_CODE)
                                            .matchesRegexes("${__P(RESP_CODE_REGEX,2\\d\\d)}"),
                                    regexExtractor("petId", "${__P(PET_ID_REGEX,)}")
                                            .template("$1")
                                            .matchNumber(1)
                            )
            );

    // TG 3: Checkout
    DslThreadGroup checkout = threadGroup("TG - Checkout (Petstore)")
            .rampToAndHold(
                    Constants.CHECKOUT_USERS,
                    Duration.ofSeconds(Constants.CHECKOUT_RAMP_SEC),
                    Duration.ofSeconds(Constants.CHECKOUT_HOLD_SEC()))
            .children(
                    httpDefaults().url(BaseUrls.PETSTORE),
                    uniformRandomTimer(
                            Duration.ofMillis(Constants.THINK_OFFSET_MS()),
                            Duration.ofMillis(Constants.THINK_RANDOM_MAX_MS())),
                    httpHeaders().header("Accept", Inputs.ACCEPT_HEADER_VALUE),

                    httpSampler("POST order", Routes.Petstore.ORDER)
                            .post(Payloads.ORDER_BODY, ContentType.APPLICATION_JSON)
                            .children(
                                    responseAssertion()
                                            .fieldToTest(TargetField.RESPONSE_CODE)
                                            .matchesRegexes("${__P(RESP_CODE_REGEX,2\\d\\d)}")
                            )
            );

    return testPlan(
            httpCookies(),
            httpHeaders().header("User-Agent", "jmeter-java-dsl-demo"),
            login, dashboard, checkout
    );
  }
}
