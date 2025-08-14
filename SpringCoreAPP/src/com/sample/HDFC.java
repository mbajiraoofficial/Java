package com.sample;

public class HDFC implements IBank{
	public HDFC(String str)
	{
		System.out.println("Received Paramter:"+str);
	}
	public double getROI()
	{
		return 7.2;
	}
}
