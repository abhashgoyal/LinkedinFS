package com.infy.recruitmentms.utility;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.infy.recruitmentms.exception.JobNotFoundException;

@Aspect
@Component
public class LoggingAspect
{

    private static final Log LOGGER = LogFactory.getLog(LoggingAspect.class);

    @AfterThrowing(pointcut = "execution(* com.infy.recruitmentms.service.*impl.*(..))",throwing = "exception")
    public void logServiceException(JobNotFoundException exception)
    {
	// code
    	LOGGER.error(exception.getMessage(), exception);
    }

}
