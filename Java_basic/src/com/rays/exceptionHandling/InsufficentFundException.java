package com.rays.exceptionHandling;

public class InsufficentFundException extends RuntimeException {
          public InsufficentFundException() {
        	  super("not enough fund");
          }
}
