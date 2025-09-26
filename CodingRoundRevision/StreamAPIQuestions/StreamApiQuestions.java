import java.lang.*;
import java.util.*;
import java.util.function.*;


// Functional Interface
@FunctionalInterface
interface Functional_1{
	public String writeDetails(String name, int age, String address);
}


// Lambda Expressions
class LambdaExpression{
	public static void main(String args[]){
		Functional_1 func = (x, y, z) -> {
			return "My name is "+x+", my age is "+y+" and I am from "+z;
		};
		String details = func.writeDetails("Sudeep", 30, "Shimla");
		System.out.println(details);
	}
}

// Method Reference
class MethodReference{
	//Static 
	public static String myDetails(String name, int age, String address){
		return "My name is "+name+", my age is "+age+" and I am from "+address;
	}
	
	//Instance
	public String myDetails2(String name, int age, String address){
		return "My name is "+name+", my age is "+age+" and I am from "+address;
	}
	
	//Constructor is only used where he method return type is void
	
	public static void main(String args[]){
		Functional_1 func = MethodReference::myDetails;
		String details = func.writeDetails("Pooja", 28, "Gurgaon");
		System.out.println(details);
		System.out.println("===========================");
		MethodReference mr = new MethodReference();
		Functional_1 func2 = mr::myDetails2;
		String details2 = func2.writeDetails("Yuvraj", 24, "Punjab");
		System.out.println(details2);
	}
}

// Predefind Functional Interface in Java 8 :-
/*
Function<T, R> : apply();
Bi-Function<T, U, R> : apply();
Consumer<T> : accept();
Bi-Consumer<T, U> : accept();
Predicate <T> ; test();
Bi-Predicate<T, U> : test();
Supplier<T> : get();
Unary Operator<T> : apply();
BinaryOperator<T, T> : apply(); 
*/

// 1. Function :-
class TestFunction{
	public static void main(String args[]){
		Function<String, String> func = (x) ->{
			return "My name is Sudeep and I am from "+x;
		};
		String ans = func.apply("Punjab");
		System.out.println(ans);
	}
}

class TestBiFunction{
	public static void main(String args[]){
		BiFunction<String,Integer,String> biFunc = (x,y) -> {
			return "In "+x+", I got "+y+" marks";
		};
		String ans = biFunc.apply("Maths", 54);
		System.out.println(ans);
	}
}

class TestConsumer{
	public static void main(String args[]){
		Consumer<String> con = (x) -> {
			System.out.println(x+" is a very beautiful city");
		};
		con.accept("Kolkata");
	}
}

class TestBiConsumer{
	public static void main(String args[]){
		BiConsumer<String, Integer> biCon = (x, y) -> {
			System.out.println(x+" is a very beautiful city with "+y+" rivers");
		};
		biCon.accept("Utrakhand",100);
	}
}

class TestSupplier{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		String x = sc.next();
		Supplier<String> sup = () -> {
			return "Hello "+ x;
		};
		System.out.println(sup.get());
	}
}


class TestSupplier_2{
	public static void main(String args[]){
		//Scanner sc = new Scanner(System.in);
		//int num = sc.nextInt();
		Integer num = Integer.parseInt(args[0]);
		Supplier<Integer> sup = () -> {
			return num * num; 
		};
		System.out.println(sup.get());
	}
}

class TestPredicate{
	public static void main(String args[]){
		Predicate<Integer> pre = (x) -> {
			if(x < 53){
				return true;
			}else{
				return false;
			}
		};
		boolean res = pre.test(59);
		if(res){
			System.out.println("Less than 53");
		}else{
			System.out.println("More than 53");
		}
	}
}

class TestBiPredicate{
	public static void main(String args[]){
		BiPredicate<String, Integer> biPre = (x, y) -> {
			if(x.equalsIgnoreCase("Sudeep") && y == 30){
				return true;
			}else{
				return false;
			}
		};
		boolean res = biPre.test("Sudeep", 30);
		if(res){
			System.out.println("My name is Sudeep and my age is 30");
		}else{
			System.out.println("Error in code");
		}
	}
}

