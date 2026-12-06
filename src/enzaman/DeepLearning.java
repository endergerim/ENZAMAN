package enzaman;

public class DeepLearning {
	private BlockSite siteBlocker;
    private ConsoleReader reader;

    private String[] sites = {
        "https://www.3dyayinlari.com/video-cozumler",
        "https://ucdortbesvideo.frns.in/",
        "https://dijital.palmeyayinevi.com/SolutionApp/SolutionPublic/Solutions",
        "https://aydindijital.com/SolutionApp/SolutionPublic/Solutions"
    };
    public DeepLearning(ConsoleReader reader) {
        this.siteBlocker = new BlockSite();
        this.reader = reader;
    }

 
    public void askAndBlock() {
        String answer = reader.readLine("Derin Öğrenme açılsın mı? (e/h):");

        if (answer.toLowerCase(Locale.forLanguageTag("tr")).equals("e")) {
            siteBlocker.blockSites(sites);
            System.out.println("Derin Öğrenme açıldı video çözüm uygulamalarına erişim engellendi.");
        } else {
            System.out.println("Derin Öğrenme açılmadı.");
        }
    }
}


