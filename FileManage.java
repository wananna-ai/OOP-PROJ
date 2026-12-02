import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class FileManage {
    public static final String DATA_FILE = "politiq_data.txt";

    public static String encodeField(String value) {
        String safeValue = value == null ? "" : value;
        return "B64:" + Base64.getEncoder().encodeToString(safeValue.getBytes(StandardCharsets.UTF_8));
    }

    public static String decodeField(String value) {
        if (value.startsWith("B64:")) {
            byte[] decoded = Base64.getDecoder().decode(value.substring(4));
            return new String(decoded, StandardCharsets.UTF_8);
        }
        return value;
    }

    public static String encodeRecord(String[] record) {
        String[] encoded = new String[record.length];
        for (int i = 0; i < record.length; i++) {
            encoded[i] = encodeField(record[i]);
        }
        return String.join(";;", encoded);
    }
}
