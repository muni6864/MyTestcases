package Demo1;

public class pojo_class {
	
	private int id;
	private String name;
	private String marks;
	private String Class;
	
	
	public pojo_class(int id, String name, String marks, String class1) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.Class = class1;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMarks() {
		return marks;
	}
	public void setMarks(String marks) {
		this.marks = marks;
	}
	//public String getClass() {
		//return Class;
	//}
	public void setClass(String class1) {
		Class = class1;
	}
	

}
