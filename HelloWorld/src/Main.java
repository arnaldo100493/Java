import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        //Hola Mundo

        System.out.println("Hola Java!");

        String myString = "Esto es una cadena de texto";
        myString = "Aquí cambió el valor de la cadena de texto";
        System.out.println(myString);

        final String myConstant = "Esto es una cadena de texto constante";

        Integer myInt = 7;
        myInt = myInt + 4;
        System.out.println(myInt);
        System.out.println(myInt - 1);

        Double myDouble = 6.5;
        System.out.println(myDouble);

        Float myFloat = 6.5f;
        System.out.println(myFloat);

        System.out.println(myDouble + " " + myString + " " +  myFloat + " " +  myInt);

        Boolean myBoolean = true;
        myBoolean = false;
        System.out.println(myBoolean);

        myBoolean = null;
        System.out.println(myBoolean);

        myFloat = null;
        if(myFloat != null) {
            System.out.println(myFloat + 10);
            System.out.println("My Float es distinto de nulo.");
        } else {
            System.out.println("My Float es igual a nulo.");
        }

        if(myInt == 11) {
            System.out.println("My Int es igual a 11.");
        } else if(myInt == 12) {
            System.out.println("My Int es igual a 12.");
        } else {
            System.out.println("My Int no es igual a 11 ni 12.");
        }

        List<String> myList = new ArrayList<>();
        myList.add(myString);
        myList.add(myInt.toString());
        System.out.println(myList);

        Map<String, String> myMap = new HashMap<>();
        myMap.put("string", myString);
        myMap.put("int", myInt.toString());
        System.out.println(myMap);
        System.out.println(myMap.get("int"));

        for (int index = 0; index < myList.size(); index++) {
            System.out.println(myList.get(index));
        }

        Main myMain = new Main();
        System.out.println(myMain.myFunction(5, 2));
        System.out.println(myMain.myFunction(3, 126369));

    }

    public int myFunction(int myFirstNumber, int mySecondNumber) {
        return myFirstNumber + mySecondNumber;
    }
}