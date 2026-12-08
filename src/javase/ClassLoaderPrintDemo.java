package javase;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class ClassLoaderPrintDemo {
    public static void main(String[] args) throws Exception {
        // 1. 当前类
        System.out.println("当前类加载器: " + ClassLoaderPrintDemo.class.getClassLoader());

        // 2. String 类 (Bootstrap)
        System.out.println("String类加载器: " + String.class.getClassLoader());

        // 3. XML 抽象类 (也在 rt.jar 中，所以也是 Bootstrap)
        System.out.println("DocumentBuilder(抽象类)加载器: " + DocumentBuilder.class.getClassLoader());

        // 4. 尝试获取具体的实现类加载器 (通常由 ExtClassLoader 或 AppClassLoader 加载)
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        // 注意：newInstance() 返回的具体实现类可能因环境而异
        System.out.println("XML工厂实现类: " + factory.getClass().getName());
        System.out.println("XML工厂实现类加载器: " + factory.getClass().getClassLoader());

        // 5. 打印加载器层级
        printHierarchy(ClassLoaderPrintDemo.class.getClassLoader());
    }

    private static void printHierarchy(ClassLoader cl) {
        int level = 0;
        while (cl != null) {
            System.out.println("Level " + level + ": " + cl);
            cl = cl.getParent();
            level++;
        }
        System.out.println("Level " + level + ": Bootstrap ClassLoader (null)");
    }
}

