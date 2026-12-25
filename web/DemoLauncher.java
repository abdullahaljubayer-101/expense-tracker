import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

// Only for the browser demo. It starts the normal app with some sample amounts.
public class DemoLauncher {
    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("data"));

        try (InputStream sample = DemoLauncher.class.getResourceAsStream("/sample-wallet.txt")) {
            Files.copy(sample, Path.of("data", "wallet.txt"), StandardCopyOption.REPLACE_EXISTING);
        }

        Main.main(args);
    }
}
