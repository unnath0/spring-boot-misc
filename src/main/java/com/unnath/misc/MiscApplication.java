package com.unnath.misc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class MiscApplication {
  private static final Logger log = LoggerFactory.getLogger(MiscApplication.class);

  public static void main(String[] args) {
    SpringApplication.run(MiscApplication.class, args);

    log.info("Application started");
    log.error("No real error actually");
  }

}
