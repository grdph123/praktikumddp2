public class AsciiArt {
    public static String getArt() {
        return String.join("\n",
            "x:__--__",
            "x:^__^",
            "x:0__0",
            "x:?__?"
        ) + "\n";
    }

    public static void main(String[] args) {
        System.out.print(getArt());
    }
}
// TP DDP2
