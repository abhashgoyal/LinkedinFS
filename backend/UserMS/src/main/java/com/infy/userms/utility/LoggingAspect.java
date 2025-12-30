package com.infy.userms.utility;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.infy.userms.exception.UserNotFoundException;

@Aspect
@Component
public class LoggingAspect
{

    private static final Log LOGGER = LogFactory.getLog(LoggingAspect.class);

    @AfterThrowing(pointcut = "execution(* com.infy.userms.service.UserService.*(..))",throwing = "exception")
    public void logServiceException(UserNotFoundException exception)
    {
	// code
    	LOGGER.error(exception.getMessage(), exception);
    }

}
