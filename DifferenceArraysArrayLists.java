
/* Array vs. ArrayList
This code demonstrates the difference between Arrays and ArrayLists. 
*/
import java.util.ArrayList;
import java.util.Arrays;

public class DifferenceArraysArrayLists 
{
    public static void main(String[] args)
    {
        System.out.println("Arrays vs. ArrayLists using Skittles");
        // Using an Array fixed size
        System.out.println("Using an Array fixed size:");
        String[] sealedPack = new String[3]; 
        sealedPack[0] = "Red";
        sealedPack[1] = "Purple";    
        sealedPack[2] = "Green";
        System.out.println("The size of the sealed pack is: " + sealedPack.length);
        
        // Using an ArrayList dynamic size 
        System.out.println("Using an ArrayList to add/remove:");
        ArrayList<String> openPack = new ArrayList<String>();
        openPack.add("Red");
        openPack.add("Purple");
        openPack.add("Green");
        openPack.add("Yellow");
        openPack.remove("Yellow");
        openPack.add("Orange");
        
        System.out.println("The size of the open pack is: " + openPack.size());
        //Array stores primitives like counting skittles per flavor
        int[] skittlesCount = {5, 6, 7, 8, 9}; // Red, Purple, Green, Yellow, Orange
        System.out.println("Array counting Skittles per flavor primitives: " + Arrays.toString(skittlesCount));

        //ArrayList can only hold objects, Java automatically converts primitives
        ArrayList<Integer> skittlesCountList = new ArrayList<Integer>();
        skittlesCountList.add(5); // Red
        skittlesCountList.add(6); // Purple    
        skittlesCountList.add(7); // Green
        skittlesCountList.add(8); // Yellow
        skittlesCountList.add(9); // Orange
        System.out.println("ArrayList counting Skittles per flavor objects: " + skittlesCountList);

        //Array use bracket to grab or swap a Skittle flavor
        String[] packFlavors = {"Red", "Purple", "Green"};
        System.out.println("First flavor in the pack: " + packFlavors[0]);
        packFlavors[0] = "Yellow"; // Swapping Red for Yellow
        System.out.println("First flavor in the pack after swap: " + packFlavors[0]);

        //ArrayList use .get() and .set() to grab or swap a Skittle flavor
        ArrayList<String> openPackFlavors = new ArrayList<String>(Arrays.asList("Orange", "Purple", "Green"));
        System.out.println("First flavor in the open pack: " + openPack.get(0));
        openPack.set(0, "Yellow"); // Swapping Orange for Yellow
        System.out.println("First flavor in the open pack after swap: " + openPack.get(0));

        //Array you can't add or remove. You have to crate a new array
        String[] biggerPack = new String[5];
        System.arraycopy(sealedPack, 0, biggerPack, 0, sealedPack.length);
        biggerPack[3] = "Yellow";
        biggerPack[4] = "Orange";
        System.out.println("Bigger pack with new flavors: " + Arrays.toString(biggerPack));

        //ArrayList you can easily add or remove flavors
        openPack.add("Yellow");
        openPack.add("Orange");
        openPack.remove("Green");
        System.out.println("Open pack with new flavors: " + openPack);  
    }


}
