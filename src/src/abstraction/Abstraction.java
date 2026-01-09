package src.abstraction;

public class Abstraction {
/*
 * -------Abstraction---------
 * # Process of hiding implementation details in the program.
 * # To achieve abstraction:
 * 1> Abstract class:
 * # Class which contains abstract( unimplemented) methods and non- abstract methods are called 
 * 	 the abstract class.
 * 	a> Abstract Method:
 * 	->Method which does not have body/ implementation.
 * 	-> Syntax:
 *     abstract return_type method_name();// here is only definition not the body.
 *     eg: 
 *     abstract void print();
 *     abstract int getArea(int l, int b);
 *  # Every abstract class must have at least one child class and child class must override abstract
 *  	  methods.
 * # We cannot create object of the abstract class cause abstract class contain abstract methods or
 *   we can say  unimplemented methods.
 * # Level of abstraction 0-100%.
 * -> Syntax for the abstract class:
 *    abstract class class-name{
 *    // abstract methods:
 *    	abstract void sms();
 *    // non abstract methods:
 *    	 void sum(){
 *   
 *    }
 *    }
 *    note: here we didn't discuss about the variable because abstraction is known as hiding process so 
 *    it is only done for methods.
 * 
 * 
 * 2> Interface:(realization relation)
 * # Same as class which contains public abstract methods and public static final variables is known as
 *  	 interface.
 *  # Interface only contains the abstract methods but not variables. Methods are by default abstract
 *  in the interface so we do not have to write the keyword abstract in interface.
 * # Every interface must have at  least one implementation class and implementation class must
 *  override abstract methods. Interface are directly abstracted and doesn't need to write abstraction.
 *  # 100% ABSTRACTION.
 * # We can inherit multiple interface.(i.e. multiple inheritance exists in java with interface)
 * # Syntax:
 * 		interface interface_name{
 * 		// public abstract methods.
 * 		// public static final variables.
 * }
 * eg:
 * class X{
 * }
 * interface A{
 * }
 * interface B implements X{
 * }
 * interface C extends A{
 * }
 * Note: Interface which does not have anything inside but have only name is known as mark/markable interface.
 * eg public interface Series{
 * // nothing in between the interface.
 * }
 * Other important facts:
 * a) Interface extends interface and there can't be multiple inheritance between the interfaces.
 * b) interface implements the class but does not inherit.
 * c) A class can implement multiple interface.
 */

}
