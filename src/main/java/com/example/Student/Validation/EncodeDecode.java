package com.example.Student.Validation;

import java.util.Base64;

public class EncodeDecode {
	public static String encode(String input) {
        return Base64.getEncoder()
                     .encodeToString(input.getBytes());
    }

    public static String decode(String encodedInput) {
        byte[] decodedBytes = Base64.getDecoder().decode(encodedInput);
        return new String(decodedBytes);
    }

}
