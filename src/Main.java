public class Main {
    public static void main(String[] args){
        System.out.println("Die Uhrzeit ist: ");

        Connection c = new Connection("time-b.timefreq.bldrdoc.gov", 13);

        String Leerzeile = c.receive();
        String ServerTime = c.receive();
        System.out.println("Serverzeit: " + ServerTime);

        c.close();

    }
}
