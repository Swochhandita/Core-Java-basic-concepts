package src.javacollection;

public class Book {
private String name;
private int id;
private String Author;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getAuthor() {
	return Author;
}
public void setAuthor(String author) {
	Author = author;
}
@Override
public String toString() {
	return "Book [name=" + name + ", id=" + id + ", Author=" + Author + "]";
}

}
