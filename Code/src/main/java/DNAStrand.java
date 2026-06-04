public class DNAStrand {
    private String dna;

    public DNAStrand(String dna) {
        this.dna = dna;
    }

    public boolean isValidDNA() {
        if (dna == null || dna.length() == 0) {
            return false;
        }

        for (int i = 0; i < dna.length(); i++) {
            char c = dna.charAt(i);

            if (c != 'A' && c != 'T' && c != 'C' && c != 'G') {
                return false;
            }
        }

        return true;
    }

    public String complementWC() {
        String result = "";

        for (int i = 0; i < dna.length(); i++) {
            char c = dna.charAt(i);

            if (c == 'A') {
                result += "T";
            } else if (c == 'T') {
                result += "A";
            } else if (c == 'C') {
                result += "G";
            } else if (c == 'G') {
                result += "C";
            }
        }
        return result;
    }

    public String palindromeWC() {
        String result = "";

        for (int i = dna.length() - 1; i >= 0; i--) {
            result += dna.charAt(i);
        }

        return result;
    }

    public boolean containsSequence(String seq) {
        return dna.contains(seq);
    }

    public String toString() {
        return dna;
    }
}