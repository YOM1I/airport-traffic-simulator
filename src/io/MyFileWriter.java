package io;

import aerodrom.Aerodrom;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MyFileWriter {

    public static void writeAirports(String filename, List<Aerodrom> list) throws IOException {
    	try {
        Path p = Path.of(filename);
        if (p.getParent() != null) Files.createDirectories(p.getParent());

        StringBuilder sb = new StringBuilder("Name|IATA|X|Y\n");
        for (Aerodrom a : list) {
            String name = (a.getNaziv() == null) ? "" : a.getNaziv().replace("|", "/");
            sb.append(name).append('|')
              .append(a.getJTK()).append('|')
              .append(a.getX()).append('|')
              .append(a.getY()).append('\n');
        }
        Files.writeString(p, sb.toString()); 
    	}
    	catch (IOException e) {
			
		}
    }
}
