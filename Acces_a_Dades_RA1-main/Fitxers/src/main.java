import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class main {

	public static void main(String[] args) {
		/** NIO **/
		
		if (args.length == 0) {
			System.out.println("Es te que ficar una ruta");
			return;
		} else {
			Path path = Paths.get(args[0]);
			 try {
				 if (!Files.exists(path)) {
					System.out.println("El valor que has ficat NO es una ruta");
					return;
				 } else {
						DirectoryStream<Path> stream = Files.newDirectoryStream(path);
						for (Path element : stream) {
							System.out.println(element.getFileName());
						}
				 }

				} catch (IOException e) {
					// TODO Auto-generated catch block
					System.out.println(e);
				}
		}
		
		
		
	//	System.out.println(path.getRoot());
		
		
		
		
		
		

		
		
		/** IO **/
		
		String s2 = "C:/Users/user/Documents/index.html";
		
		File f2 = new File(s2);
		
		
		//System.out.println(f2.getName());

	}

}
