package io.github.maxik2345.data.parser;

import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public final class ParserFactory {
    private static final Map<String, DataParser> PARSERS = Map.of(
            ".csv", new CsvDataParser(),
            ".xml", new XmlDataParser()
    );

    private ParserFactory() {
    }

    public static DataParser forPath(Path path) throws UnsupportedFormatException {
        Path filename = path.getFileName();
        String name = filename == null ? "" : filename.toString();
        int dotIndex = name.lastIndexOf('.');
        String extension = dotIndex < 0 ? "" : name.substring(dotIndex).toLowerCase(Locale.ROOT);

        DataParser parser = PARSERS.get(extension);
        if (parser == null) {
            String supportedExtensions = PARSERS.keySet().stream()
                    .sorted()
                    .collect(Collectors.joining(" или "));
            throw new UnsupportedFormatException(
                    "Поддерживаются файлы с расширением " + supportedExtensions);
        }
        return parser;
    }
}
