# JMeter Java DSL — Automated Petstore JMX Generation (Login, Dashboard, Checkout)

This repository shows how to **generate a JMeter `.jmx` file through automation** using the **JMeter Java DSL**.
No API details are hard-coded in Java or the JMX: base URL, paths, headers/params, request bodies, and regex patterns all come from **JMeter properties**.
All **load knobs** (threads, ramp-up, think time, duration in hours) are centralized in `Constants.java` and can be overridden with `-D` flags at generation time.

> Thread Groups: **Login**, **Dashboard**, **Checkout** — modeled against Petstore.

## Project Structure
```
config/env.properties            # Runtime properties (Petstore base URL, endpoints, bodies, regex)
src/main/java/com/example/jmx
  ├─ api/
  │  ├─ BaseUrls.java            # ${__P(...)} base URL
  │  ├─ Routes.java              # ${__P(...)} endpoint paths
  │  ├─ Inputs.java              # ${__P(...)} headers & query params
  │  └─ Payloads.java            # ${__P(...)} full JSON bodies (can use ${vars})
  ├─ config/
  │  └─ Constants.java           # threads, ramp-up, hours, think window (overridable with -D)
  ├─ plans/
  │  └─ AllInOne_Petstore_Regex.java  # plan with three TGs (Login, Dashboard, Checkout)
  └─ GeneratePetstoreJmx.java    # saves generated/petstore_all.jmx
generated/                        # JMX output (gitignored)
results/                          # JMeter reports (gitignored)
.github/workflows/jmeter-petstore.yml # optional CI to auto-generate + run
```

## IntelliJ Import
1. **File → New → Project from Existing Sources…** and select this folder.
2. IntelliJ detects Maven — choose **Open as Project**.
3. Ensure **Java 17+** SDK is set for the project.

## Generate the JMX
```bash
mvn -q -DskipTests package

mvn -q exec:java -Dexec.mainClass=com.example.jmx.GeneratePetstoreJmx   -DLOGIN_USERS=5 -DLOGIN_RAMP_SEC=10 -DLOGIN_HOURS=0.05   -DDASH_USERS=5  -DDASH_RAMP_SEC=10  -DDASH_HOURS=0.05   -DCHECKOUT_USERS=5 -DCHECKOUT_RAMP_SEC=10 -DCHECKOUT_HOURS=0.05   -DTHINK_MIN_MS=200 -DTHINK_MAX_MS=600
# → generated/petstore_all.jmx
```

## Run the JMX in JMeter
```bash
jmeter -n -t generated/petstore_all.jmx -q config/env.properties   -l results/run.jtl -e -o results/html
```
