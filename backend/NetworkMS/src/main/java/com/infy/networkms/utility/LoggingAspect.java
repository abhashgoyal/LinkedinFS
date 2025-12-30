package com.infy.networkms.utility;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.infy.networkms.exception.LinkedInException;

@Aspect
@Component
public class LoggingAspect {

    private static final Log LOGGER = LogFactory.getLog(LoggingAspect.class);

    @AfterThrowing(pointcut = "execution(* com.infy.networkms.service*.*(..))", throwing = "exception")
    public void logException(LinkedInException exception) {
    	LOGGER.error(exception.getMessage(), exception);
    }

}
