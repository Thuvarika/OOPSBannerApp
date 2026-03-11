/**
 * OOPSBannerApp
 * Displays OOPS in banner format using inline array initialization
 * and String.join()
 *
 * @author Thuva
 * @version 1.4
 */

public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] banner = {

            String.join(" ", " *** ", " *** ", " **** ", " **** "),
            String.join(" ", "*   *", "*   *", "*   *", "*    "),
            String.join(" ", "*   *", "*   *", "*   *", "*    "),
            String.join(" ", "*   *", "*   *", "**** ", " *** "),
            String.join(" ", "*   *", "*   *", "*    ", "    *"),
            String.join(" ", "*   *", "*   *", "*    ", "    *"),
            String.join(" ", " *** ", " *** ", "*    ", "**** ")

        };

        for (String line : banner) {
            System.out.println(line);
        }

    }

}