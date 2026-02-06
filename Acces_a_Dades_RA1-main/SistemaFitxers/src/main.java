import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileTime;

public class main {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// No puc fer == perque es una cadena, les cadenes van amb .equals()
		if(args.length == 3 && args[0].equals("-m") || args.length==2) {
			
			Path cami1;
			Path cami2;
			Boolean mourer = false;
			
			
			if(args.length == 3 && args[0].equals("-m")){
				cami1 = Paths.get(args[1]);
				cami2 = Paths.get(args[2]);
				mourer = true;
			} else {
				cami1 = Paths.get(args[0]);
				cami2 = Paths.get(args[1]);
			}
			
			
			if(!Files.exists(cami1) || !Files.exists(cami2)) {
				System.out.println("ERROR: Una de les rutes introduides NO existeix");
				return;
			}
			
			
			// Fins aqui, he mirat que introdueixi 2 rutes, i que siguin rutes REALS.
			
			
			/**
			 * Ara fem el try try(){} perque aixi esborra el stream automaticament
			 * El stream es una especie de coleccio, en el nostre cas son elements d'una ruta que es una carpeta
			 * 
			 * Despres fem un foreach dels path i fem:
			 * 
			 * 1r pas: Path rutadesti = cami2.resolve(arxiu.getFileName());
			 * aixo ens retorna una ruta on ajunta la ruta de la carpeta desti i el nom de l'arxiu
			 * 
			 * 2n pas: Files.copy(arxiu, rutadesti, StandardCopyOption.REPLACE_EXISTING);
			 * pilla la ruta del arxiu individual, la ruta completa junta i el metode reemplaçar si existeix
			 * 
			 */
			
			
			try (DirectoryStream<Path> stream = Files.newDirectoryStream(cami1)){
				
				
				for (Path arxiu : stream) {
					
					
					Path rutadesti = cami2.resolve(arxiu.getFileName());
					
					FileTime arxiuAcopiar = Files.getLastModifiedTime(arxiu);
					
					FileTime arxiuExistentDesti = Files.getLastModifiedTime(rutadesti);
					
					// ERROR
					// Quan ja tinc la rutadesti que es la ruta concatenada amb l'arxiu comprobo si existeix
					if (Files.exists(rutadesti) && mourer == false) {
						
						if (arxiuAcopiar.compareTo(arxiuExistentDesti) > 0) {
							
							Files.copy(arxiu, rutadesti, StandardCopyOption.REPLACE_EXISTING);
							
						}
						
						
					} else if (!Files.exists(rutadesti) && mourer == false) {
						
						Files.copy(arxiu, rutadesti, StandardCopyOption.REPLACE_EXISTING);
						
					}
					
					
					if (Files.exists(rutadesti) && mourer == true && arxiuAcopiar.compareTo(arxiuExistentDesti) > 0) {
						
						Files.move(arxiu, rutadesti, StandardCopyOption.REPLACE_EXISTING);
						
					} else if(!Files.exists(rutadesti) && mourer == true) {
						Files.move(arxiu, rutadesti, StandardCopyOption.REPLACE_EXISTING);
					}
					
					
					
					
				}
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		} else {
			System.out.println("Error, es te que ficar 2 valors, ORIGEN i DESTI");
			return;
		}
	}

}

/**
 * Files.delete(path)
 * 
 */

/*
 * C:/Users/user/Desktop
 * C:/Users/user/Pictures
 */
