import com.oceanview.util.PasswordUtil;

public class GenerateHash {
    public static void main(String[] args) {
        String hash = PasswordUtil.hashPassword("123");
        System.out.println("HASH_OUTPUT_START");
        System.out.println(hash);
        System.out.println("HASH_OUTPUT_END");
    }
}
