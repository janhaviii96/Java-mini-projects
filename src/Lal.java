import java.util.ArrayList;
//LAL means learning arrayList
public class Lal {
    public static void main(String[] args) {
        //MAKING AN ARRAYLIST
        ArrayList<Integer> list1 = new ArrayList<Integer>();

        //Adding elements
        list1.add(5);
        list1.add(10);
        list1.add(15);
        list1.add(20);
        list1.add(25);
        list1.add(30);
        System.out.println(list1);

       int arraySize = list1.size();
        if( list1.size() %2 == 0)
            list1.remove( list1.get(arraySize/2));
        else  list1.remove( list1.get(arraySize/2 +1));




        //TO GET ELEMENTS
        int element = list1.get(1);
        int element2 = list1.get(3);
        System.out.println(element);
        System.out.println(element2);
        System.out.println(element + element2);

        //TO INSERT ELEMENT IN BTW
        list1.add(1, 2);
        list1.add(4, 4);
        list1.add(5, 3);
        list1.add(8, 9);
        System.out.println(list1);

        //TO SET AN ELEMENT
        list1.set(5, 0);
        list1.set(8, 0);
        list1.indexOf(5);
        System.out.println(list1);

        //TO DELETE AN ELEMENT
        list1.remove(5);

        System.out.println(list1);

        //TO SEE SIZE OF ArrayList
        int size = list1.size();
        System.out.println(size);

        for( int i =0 ; i< list1.size() ; i++)
        {
            System.out.println(list1.get(i));
        }


    }
}








