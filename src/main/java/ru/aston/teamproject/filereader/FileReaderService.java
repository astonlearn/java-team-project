package ru.aston.teamproject.filereader;

import ru.aston.teamproject.fill.Fillable;
import ru.aston.teamproject.model.Amplifier;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public class FileReaderService implements Fillable {

    @Override
    public List<Amplifier> fill() {

        try (InputStream inputStream = FileReaderService.class
                .getClassLoader()
                .getResourceAsStream("amplifiers.json")) {

            if (inputStream == null) {
                throw new IllegalArgumentException("Файл не найден!");
            }

            ObjectMapper mapper = new ObjectMapper();

            JsonNode node = mapper.readTree(inputStream);

            JsonNode amplifiers = node.path("amplifiers");

            if (amplifiers.isMissingNode() || !amplifiers.isArray()) {
                return Collections.emptyList();
            }

            return mapper.convertValue(
                    amplifiers,
                    new TypeReference<List<Amplifier>>() {
                    }
            );

        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Не удалось прочитать файл: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
