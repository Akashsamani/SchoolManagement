package com.filter;


import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;


public class RequestCount extends AbstractInterceptor {

    private static int count = 0;

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        count++;

        String actionName = invocation.getProxy().getActionName();

        System.out.println("Request Count: " + count);
        System.out.println("Action Name: " + actionName);


        return invocation.invoke();
    }
}
