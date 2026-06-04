import java.util.Arrays;

public class TempMedian {

    public static float medianTemp(int startTemp, String symbols) {
        int[] temps = new int[symbols.length() + 1];
        temps[0] = startTemp;

        for (int i = 0; i < symbols.length(); i++) {
            char c = symbols.charAt(i);
            if (c == '.') {
                temps[i + 1] = temps[i];
            } else if (c == '+') {
                temps[i + 1] = temps[i] + 1;
            } else if (c == '-') {
                temps[i + 1] = temps[i] + 1;
            }
        }
        Arrays.sort(temps);
        int n = temps.length;
        if (n % 2 == 1) {
            return temps[n / 2];
        } else {
            return (temps[n / 2 - 1] + temps[n / 2]) / 2;
        }
    }
}