package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MyService {

    private static final Logger logger = LoggerFactory.getLogger(MyService.class);

    public void doSomething() {
        logger.debug("Đây là log DEBUG");
        logger.info("Đây là log INFO");
        logger.warn("Cảnh báo: log WARN");
        logger.error("Lỗi nghiêm trọng: log ERROR");
    }
}
