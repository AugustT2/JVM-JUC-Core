package javase.hotclass;

/**
 * @author EDing3
 * @create 2021/4/20 10:02
 */
public class IntegerDemo {
    public static void main(String[] args) {
        Integer i = 10;
        int i02 = 10;
        //只要有几个基本类型就按照基本类型来比较
        System.out.println(i == i02);
        System.out.println(System.getProperty("java.class.path"));
    }
}
