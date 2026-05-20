package com.arraysmethod1;

public class Array9 {

	public static void main(String[] args) {
		long[] arr= new long[3];
		
		arr[0]=100000L;
		arr[1]=200000L;
		arr[2]=300000L;
		
		for(long i=0;i<(arr.length);i++ ) {
			System.out.println(arr[(int) i]);
		}

	}

}
