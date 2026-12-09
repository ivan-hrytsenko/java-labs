import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {
        String sourcePath = "lab1/src/TestModule.java";
        String classPath = "lab1/bin";
        File sourceFile = new File(sourcePath);
        
        if (!sourceFile.exists()) {
            System.out.println("File " + sourcePath + " not found!");
            return;
        }

        long lastModified = sourceFile.lastModified();
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();

        System.out.println("Watching " + sourcePath + " for changes...");
        
        while (true) {
            long currentModified = sourceFile.lastModified();
            
            if (currentModified > lastModified) {
                lastModified = currentModified;
                Thread.sleep(500);

                System.out.println("\nChange detected! Recompiling...");
                
                int result = compiler.run(null, null, null, "-d", classPath, sourcePath);
                
                if (result == 0) {
                    CustomClassLoader loader = new CustomClassLoader(classPath);
                    Class<?> clazz = loader.loadClass("TestModule");
                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    System.out.println("Output: " + instance.toString());
                } else {
                    System.out.println("Compilation failed. Check your code.");
                }
            }
            
            Thread.sleep(1000);
        }
    }
}