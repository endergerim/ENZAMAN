package enzaman;
import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      
    	        ConsoleReader reader = new ConsoleReader();
    	        BlockSite siteManager = new BlockSite();
    	        TextSummarizer summarizer = new TextSummarizer();
    	        DeepLearning deepLearning = new DeepLearning(reader);

    	      
    	        String action = reader.readLine("Site islemi secin (1: Engel ekle, 2: Engel kaldir, 3: Atla):");
    	        if (action.trim().equals("1")) {
    	            String site = reader.readLine("Engellenecek site adini girin (ornek: example.com):");
    	            siteManager.blockSite(site);
    	        } else if (action.trim().equals("2")) {
    	            String site = reader.readLine("Engeli kaldirilacak site adini girin (ornek: example.com):");
    	            siteManager.unblockSite(site);
    	        } else if (!action.trim().equals("3")) {
    	            System.out.println("Gecersiz secim, site islemi atlandi.");
    	        }

    	        System.out.println();

    	        
    	        String text = reader.readLine("Lutfen ozetlenecek metni girin:");

    	        String summary = summarizer.summarize(text);
    	        System.out.println(summary);

    	        String topWord = summarizer.findMostFrequentWord(text);
    	        if (topWord != null) {
    	            System.out.println("En cok gecen kelime: " + topWord);
    	        } else {
    	            System.out.println("En cok gecen kelime bulunamadi.");
    	        }
    	        System.out.println();
    	        deepLearning.askAndBlock();
    	    }
    	}
    	
        
            
    	      

            
        
    

