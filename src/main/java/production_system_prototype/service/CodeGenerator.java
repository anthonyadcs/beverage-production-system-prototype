package production_system_prototype.service;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class CodeGenerator {
    private static final String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final SecureRandom random = new SecureRandom();

    public static String generateRandomCode(String initialString){
        StringBuilder code =
                new StringBuilder()
                        .append(initialString).append("-")
                        .append(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyDDmm"))).append("-");

        for(int i = 0; i < 4; i++){
            int index = random.nextInt(characters.length());
            code.append(characters.charAt(index));
        }

        return code.toString();
    }
}
