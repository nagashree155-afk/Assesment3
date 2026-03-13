public class SubSets {

    static void subset(String str, String ans){
        if(str.length()==0){
            System.out.println(ans);
            return;
        }

        subset(str.substring(1), ans + str.charAt(0));
        subset(str.substring(1), ans);
    }

    public static void main(String[] args) {
        subset("ABC","");
    }
}