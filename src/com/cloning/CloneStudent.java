package com.cloning;

public class CloneStudent implements Cloneable {
	private int sid;
	private String sname;
	CloneStudent cloneStudent=new CloneStudent();
	public int getSid() {
		return sid;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		//return super.clone();
		
		CloneStudent cloneStudent1=(CloneStudent) super.clone();
		cloneStudent1.cloneStudent=new CloneStudent();
		return cloneStudent1;
		
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}

}
