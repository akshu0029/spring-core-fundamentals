package com.tca.bean;

public class MessageSender 
{
	private String serverIP;
	private int serverPort;
	
	public void setServerIP(String serverIP)
	{
		this.serverIP= serverIP;
		System.out.println("Server IP Set: "+ serverIP);
	}
	public void setServerPort(int serverPort) {
		
		this.serverPort= serverPort;
		
		
	}
	public void send() {
		// TODO Auto-generated method stub
		
	}

}
