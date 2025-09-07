import java.util.Arrays;
public class arrays {
    public static void main(String[] args) {


        // array = a container that holds multiple values of the same data type
        //         size is fixed but we can use ArrayList if we want dynamic size
        //         stores values in an ordered way
        //         each value can be accessed by an index number
        //         index starts at 0


//new
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println(numbers[0]);



//new
        int [] newnumbers = new int[5];
        newnumbers[0] = 23;
        newnumbers[1] = 24;
        newnumbers[2] = 25;
        newnumbers[3] = 26;
        newnumbers[4] = 27;

        for (int i = 0; i < newnumbers.length; i++) {
            System.out.println(newnumbers[i]);
        }




        //new  2d array
        //int[][] arr = new int[3][4]; // 3 rows, 4 columns
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println(matrix[0][1]); 
        for(int i =0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }


      //new when no value is assigned to array 
      int[] marks = new int[5]; 
      System.out.println(marks[0]); // default value is 0
      System.out.println(marks.length); // yha pr lenght ek property hai jo array ki length batata hai
       // function me () use krte hai
       // property me . use krte hai
      boolean[] arr1 = new boolean[3];
      System.out.println(arr1[0]); // default value is false

      String[] arr2 = new String[3];
      System.out.println(arr2[0]); // default value is null




System.out.println("------------------");
// sorting function
        int[] marks2 = {97, 98, 99, 95, 96};
         for(int i=0;i<marks2.length;i++){
        System.out.print(marks2[i] + " ");
      }
        System.out.println();
      Arrays.sort(marks2);
    //   import.java.util.Arrays.sort(marks2);   ---- // it can be also used here 
      for(int i=0;i<marks2.length;i++){
        System.out.print(marks2[i] + " ");
      }


    }}




// agr hme mallum ho ki array ya string me kya stre krna hai to new element nhi use krte


    /*Escape Sequence	Meaning	Example	Output
\n	New line	System.out.println("Hello\nWorld");	Hello
World
\t	Tab (adds spaces)	System.out.println("Hello\tWorld");	Hello World
\"	Double quote inside string	System.out.println("He said \"Java is fun\"");	He said "Java is fun"
\'	Single quote	System.out.println("It\'s Java");	It's Java
\\	Backslash itself	System.out.println("C:\\Users\\Ankit");	C:\Users\Ankit */