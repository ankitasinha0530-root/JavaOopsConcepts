package com.java.core.exceptionhandling.custominheritance;

import java.io.IOException;

public class MyTestExceptionIOException extends IOException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public MyTestExceptionIOException(String message){
	    super(message);
	}


}
