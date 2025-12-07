package Practice;
public class Access_Modifier {
    String name;
    final float pi  =3.14f;
    public static void main(String[] args) {
        Access_Modifier m = new Access_Modifier();
        System.out.println("Name:"+m.name);
        System.out.println("Constant value of pi:"+ m.pi);
    }
}
