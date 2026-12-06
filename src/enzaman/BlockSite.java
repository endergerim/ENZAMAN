package enzaman;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BlockSite {
    private static final String HOSTS_PATH = "C:\\Windows\\System32\\drivers\\etc\\hosts";

    public void blockSite(String siteName) {
        if (siteName == null || siteName.trim().length() == 0) {
            System.out.println("Site adi bos olamaz.");
            return;
        }

        String cleanSite = cleanSiteName(siteName);
        String lineToAdd = "127.0.0.1 " + cleanSite;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(HOSTS_PATH, true))) {
            writer.newLine();
            writer.write(lineToAdd);
            System.out.println("Engellendi: " + lineToAdd);
        } catch (IOException e) {
            System.out.println("Dosyaya yazilirken hata olustu: " + e.getMessage());
        }
    }
    public void blockSites(String[] sites) {
        if (sites == null) {
            return;
        }

        for (int i = 0; i < sites.length; i++) {
            blockSite(sites[i]);
        }
    }

    public void unblockSite(String siteName) {
        if (siteName == null || siteName.trim().length() == 0) {
            System.out.println("Site adi bos olamaz.");
            return;
        }

        String cleanSite = cleanSiteName(siteName);
        String targetLine = "127.0.0.1 " + cleanSite;

        ArrayList<String> remainingLines = new ArrayList<>();
        boolean removed = false;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(HOSTS_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equalsIgnoreCase(targetLine)) {
                    removed = true;
                } else {
                    remainingLines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Dosya okunurken hata olustu: " + e.getMessage());
            return;
        }

        if (!removed) {
            System.out.println("Engelli listede bulunamadi: " + cleanSite);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(HOSTS_PATH, false))) {
            for (int i = 0; i < remainingLines.size(); i++) {
                writer.write(remainingLines.get(i));
                if (i < remainingLines.size() - 1) {
                    writer.newLine();
                }
            }
            System.out.println("Engel kaldirildi: " + cleanSite);
        } catch (IOException e) {
            System.out.println("Dosyaya yazilirken hata olustu: " + e.getMessage());
        }
    }

    public void unblockSites(String[] sites) {
        if (sites == null) {
            return;
        }

        for (int i = 0; i < sites.length; i++) {
            unblockSite(sites[i]);
        }
    } 
    private String cleanSiteName(String siteName) {
        String cleaned = siteName.trim().toLowerCase();
        if (cleaned.startsWith("https://")) {
            cleaned = cleaned.substring(8);
        } else if (cleaned.startsWith("http://")) {
            cleaned = cleaned.substring(7);
        }
        int slashIndex = cleaned.indexOf('/');
        if (slashIndex != -1) {
            cleaned = cleaned.substring(0, slashIndex);
        }
        return cleaned;
    }
}