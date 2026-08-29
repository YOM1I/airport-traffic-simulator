package io;

import java.awt.Frame;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import gui.util.ShowAlert;


public class MyFileReader {

	
	public static List<String> readFile(Frame onwer, String filename) throws IOException {
        Path p = Path.of(filename);

        if (Files.notExists(p) || !Files.isRegularFile(p)) {
        		new ShowAlert(((Frame)onwer), "Error","File \"" + filename + "\" ne postoji.");
     
        		throw new NoSuchFileException(filename);				
            
        }

        List<String> lines = Files.readAllLines(p); 
        
        return lines;
    }
}


