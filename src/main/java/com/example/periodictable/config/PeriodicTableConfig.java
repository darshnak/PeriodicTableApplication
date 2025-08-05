package com.example.periodictable.config;

import com.example.periodictable.model.Element;
import com.example.periodictable.repository.ElementRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
//Load the class and read data from json file the database
@Configuration
public class PeriodicTableConfig {

    private static final Pattern GROUP_PATTERN = Pattern.compile("group\\s*(\\d{1,2})", Pattern.CASE_INSENSITIVE);

    @Bean
    public CommandLineRunner loadPeriodicElements(ElementRepository elementRepo) {
        return args -> {
            //it reads JSON And save elements
            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

            InputStream jsonStream = new ClassPathResource("periodic_table.json").getInputStream();
            List<Element> elements = mapper.readValue(jsonStream, new TypeReference<>() {});

            for (Element e : elements) {
                if (e.getAlternativeName() == null || e.getAlternativeName().equalsIgnoreCase("n/a")) {
                    e.setAlternativeName("none");
                }

                if (e.getGroupBlock() != null) {
                    Matcher matcher = GROUP_PATTERN.matcher(e.getGroupBlock());
                    if (matcher.find()) {
                        e.setGroupNumber(Integer.parseInt(matcher.group(1)));
                    } else {
                        e.setGroupNumber(null);
                    }
                }
            }

            elementRepo.saveAll(elements);
 };
}
}