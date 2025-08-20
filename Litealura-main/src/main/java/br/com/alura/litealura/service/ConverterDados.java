package br.com.alura.litealura.service;
import com.fasterxml.jackson.databind.ObjectMapper;


public class ConverterDados {

    public static <T> T mapRecordToClass(Object record, Class<T> clazz) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            // Converte o record em JSON
            String json = mapper.writeValueAsString(record);
            // Mapeia o JSON para a classe desejada
            return mapper.readValue(json, clazz);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
