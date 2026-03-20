package production_system_prototype.service;

import java.security.SecureRandom;

public final class CodeGenerator {
    private static final String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final SecureRandom random = new SecureRandom();

    public static String generateRandomCode(){
        StringBuilder code = new StringBuilder();

        for(int i = 0; i < 4; i++){
            int index = random.nextInt(characters.length());
            code.append(characters.charAt(index));
        }

        return code.toString();
    }
}
