public class StringOp{
public static void main(String[] args){
String name="Mandsaur University";
System.out.println(name.length());
System.out.println(name.charAt(2));
System.out.println(name.indexOf('n'));
System.out.println(name.lastIndexOf('n'));
System.out.println(name.toUpperCase());
System.out.println(name.toLowerCase());
System.out.println(name.concat(" Mandsaur"));
System.out.println(name.startsWith("Man"));
System.out.println(name.endsWith("sity"));
System.out.println(name.isEmpty());
}
}