import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Modifier;
import java.lang.reflect.Constructor;

public class FullyQualified {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("enter the fully qualified name");

			String cname = br.readLine();
			Class<?> c = Class.forName(cname);
			System.out.println("Class Name:" + c.getClass());
			System.out.println("Package Name:" + c.getPackage());
			System.out.println("Super Class:" + c.getSuperclass());
			System.out.println("Is Interface:" + c.isInterface());
			Constructor[] con = c.getConstructors();
			for (Constructor e : con) {
				System.out.println(e);
			}
			int n = c.getModifiers();

			if (Modifier.isAbstract(n)) {
				System.out.println("Abtract");
			} else {
				System.out.println("Not Abstract");
			}
			if (Modifier.isFinal(n)) {
                System.out.println("Final");
			}
			else {
				System.out.println("Not Final");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
