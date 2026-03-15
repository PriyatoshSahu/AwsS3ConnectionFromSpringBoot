package com.Aws.LambdaDeploy.Config;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.Aws.LambdaDeploy.AwsLambdaApplication;
import com.amazonaws.serverless.exceptions.ContainerInitializationException;
import com.amazonaws.serverless.proxy.model.AwsProxyRequest;
import com.amazonaws.serverless.proxy.model.AwsProxyResponse;
import com.amazonaws.serverless.proxy.spring.SpringBootLambdaContainerHandler;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestStreamHandler;

import jakarta.ws.rs.core.Application;



//
//This class is the entry point — when AWS Lambda receives a request, it calls this class first before anything else.
//It has 3 parts:
//1. static block — runs once on cold start


public class StreamLambdaHandler implements RequestStreamHandler{

	
	private static SpringBootLambdaContainerHandler<AwsProxyRequest, AwsProxyResponse> handler;

	
//	When Lambda starts for the first time, this block boots up your entire Spring Boot application once.
//	All subsequent requests reuse the same running app — this is why it's static.
    static {
        try {
            handler = SpringBootLambdaContainerHandler.getAwsProxyHandler(AwsLambdaApplication.class);
        } catch (ContainerInitializationException e) {
            throw new RuntimeException("Spring Boot initialization failed", e);
        }
    }
    
    
    
//    2. handleRequest() — called on every request
//    Every time a request hits API Gateway → Lambda, AWS calls this method. It receives the raw request as 
//    InputStream and writes the response to OutputStream.
	@Override
	public void handleRequest(InputStream input, OutputStream output, Context context) throws IOException {
		handler.proxyStream(input, output, context);
	}
	
//	3. proxyStream() — bridges Lambda and Spring
//	javahandler.proxyStream(input, output, context);
//	```
//	This hands the request over to your Spring Boot app (your controllers, service, etc.) and lets Spring handle it like a normal HTTP request.

	
	

}
