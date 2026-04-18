public class stringBuilderClass {
    public static void main(String[] args) {
        //StringBuilder sb=new StringBuilder();

        //System.out.println(sb.capacity());
        //sb.trimToSize();
        //System.out.println(sb.capacity());
        StringBuilder sb=new StringBuilder("Umesh Kalathuru");
        System.out.println(sb.charAt(3));
      sb.setCharAt(2,'a');
        System.out.println(sb);
        sb.deleteCharAt(5);
      System.out.println(sb);
      System.out.println(sb.delete(5,14));
//        System.out.println(sb.reverse());

//        StringBuilder sb=new StringBuilder("Hello");
//        System.out.println(sb.capacity());

//        StringBuilder sb=new StringBuilder();
//        System.out.println(sb.capacity());
//        sb.append("1234567890");
//        System.out.println(sb.capacity());
//        sb.append("1234567");
//        System.out.println(sb.capacity());

//        StringBuilder sb=new StringBuilder("Hello World");
//        int[] arr={1,2,3};
//        sb.insert(sb.length(), Arrays.toString(arr));
//        System.out.println(sb);
//        StringBuilder sb=new StringBuilder("jenny khatri");
//        sb.insert(3,"123");
//        System.out.println(sb);

//        System.out.println(sb);
//        sb.append("lamba").append("CS IT");
//        System.out.println(sb);


//        StringBuilder sb=new StringBuilder("jenny");
//        sb.append("khatri").append("lamba");
//        System.out.println(sb);

    }


}
