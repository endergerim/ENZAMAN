package enzaman;

public class DeepLearning {
	private BlockSite siteBlocker;
    private ConsoleReader reader;

    private String[] sites = {
        "instagram.com",
        "www.instagram.com",
        "facebook.com",
        "www.facebook.com"
    };

    public DeepLearning(ConsoleReader reader) {
        this.siteBlocker = new BlockSite();
        this.reader = reader;
    }

 
    public void askAndBlock() {
        String answer = reader.readLine("Derin Öğrenme açılsın mı? (e/h):");

        if (answer.equalsIgnoreCase("e")) {
            siteBlocker.blockSites(sites);
            System.out.println("Derin Öğrenme açıldı video çözüm uygulamalarına erişim engellendi.");
        } else {
            System.out.println("Derin Öğrenme açılmadı.");
        }
    }
}


