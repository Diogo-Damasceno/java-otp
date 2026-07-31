package otptool;

public class Main {
    public static void main(String[] args) {
        if (args.length < 2) { System.out.println("uso: java otptool.Main <enc|dec> <dado>"); System.exit(2); }
        System.out.println(args[0].equals("enc") ? Core.encode(args[1]) : Core.decode(args[1]));
    }
}
