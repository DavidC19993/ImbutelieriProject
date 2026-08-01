package imbutUtils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonUtils {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static TestData getTestData() {

        try {
            InputStream is = JsonUtils.class
                    .getClassLoader()
                    .getResourceAsStream("user.json");

            //Transformă JSON → obiect Java
            TestData data = mapper.readValue(is, TestData.class);

            // Override cu variabile de mediu, daca sunt setate
            // (asa nu se comit credentiale reale in user.json)
            String envEmail = System.getenv("TEST_USER_EMAIL");
            String envPassword = System.getenv("TEST_USER_PASSWORD");

            if (envEmail != null && !envEmail.isBlank()) {
                data.getValidUser().setEmail(envEmail);
            }
            if (envPassword != null && !envPassword.isBlank()) {
                data.getValidUser().setPassword(envPassword);
            }

            return data;

        } catch (Exception e) {
            throw new RuntimeException("Eroare citire JSON", e);
        }
    }
}