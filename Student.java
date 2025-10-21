
public class Student {
private int sId;
private String name;
private double marks	;

public int getsId() {
	return sId;
}

public void setsId(int sId) {
	this.sId = sId;
}

@Override
public String toString() {
	return "Students [sId=" + sId + ", name=" + name + ", marks=" + marks + "]";
}
	
public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public double getMarks() {
	return marks;
}

public void setMarks(double marks) {
	this.marks = marks;
}

public 	Student(int sId, String name, double marks) {
	super();
	this.sId = sId;
	this.name = name;
	this.marks = marks;
}

}


