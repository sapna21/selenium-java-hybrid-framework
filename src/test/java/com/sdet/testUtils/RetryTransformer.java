package com.sdet.testUtils;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class RetryTransformer implements IAnnotationTransformer {

	@SuppressWarnings("rawtypes")
    @Override
    public void transform(
            ITestAnnotation annotation,
            Class testClass,
            Constructor testConstructor,
            Method testMethod) {

        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }
}

//IAnnotationTransformer allows us to modify TestNG test annotations before execution.
//transform() is called by TestNG while processing test annotations.
//setRetryAnalyzer() automatically assigns our existing RetryAnalyzer to each test method.