package me.example.yaml;

import me.example.yaml.value.YamlConverter;
import me.example.yaml.value.abs.YamlValue;
import org.jetbrains.annotations.Nullable;
import org.snakeyaml.engine.v2.api.Dump;
import org.snakeyaml.engine.v2.api.DumpSettings;
import org.snakeyaml.engine.v2.api.LoadSettings;
import org.snakeyaml.engine.v2.api.YamlOutputStreamWriter;
import org.snakeyaml.engine.v2.api.lowlevel.Compose;
import org.snakeyaml.engine.v2.common.FlowStyle;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class YamlIO {

    private final Dump dump;
    private final Compose compose;
    private final YamlConverter converter;

    public YamlIO(YamlConverter converter) {
        // yaml-engine-specific
        DumpSettings dumpSettings = DumpSettings.builder().setDefaultFlowStyle(FlowStyle.BLOCK).build();
        this.dump = new Dump(dumpSettings);
        this.compose = new Compose(LoadSettings.builder().setParseComments(true).build());

        // my implementation
        this.converter = converter;
    }


    public YamlIO() {
        this(new YamlConverter());
    }

    private void dumpInternal(@Nullable YamlValue yamlValue, YamlOutputStreamWriter writer) throws IOException {
        if (yamlValue == null) {
            writer.write("");
            return;
        }
        dump.dumpNode(converter.emit(yamlValue), writer);
    }

    public void dump(@Nullable YamlValue yamlValue, OutputStream output) throws IOException {
        YamlOutputStreamWriter writer = new YamlOutputStreamWriter(output, StandardCharsets.UTF_8);
        dumpInternal(yamlValue, writer);
        writer.flush();
    }

    public void dump(@Nullable YamlValue yamlValue, File file) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(file);
             YamlOutputStreamWriter writer =
                     new YamlOutputStreamWriter(fos, StandardCharsets.UTF_8)) {

            dumpInternal(yamlValue, writer);
        }
    }

    public String dumpToString(@Nullable YamlValue yamlValue) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (YamlOutputStreamWriter writer = new YamlOutputStreamWriter(baos, StandardCharsets.UTF_8)) {
            dumpInternal(yamlValue, writer);
        }

        return baos.toString(StandardCharsets.UTF_8);
    }
//    public void dump(File file, @Nullable YamlValue yamlValue) throws IOException {
//        try (
//                FileOutputStream fos = new FileOutputStream(file);
//                YamlOutputStreamWriter yamlOutputStreamWriter = new YamlOutputStreamWriter(fos, StandardCharsets.UTF_8)
//        ) {
//            // 1. Dump into a string instead of directly to the output stream
//            String dumped = dump.dumpToString(yamlValue);
//
//            // 2. Comment every line
//            String commented = dumped.lines()
//                    .map(line -> "# " + line)
//                    .collect(Collectors.joining("\n"));
//
//            // 3. Write it out
//            fos.write(commented.getBytes(StandardCharsets.UTF_8));
//        }
//    }

    @Nullable
    public YamlValue load(File file) throws IOException {
        try (FileReader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            return compose
                    .composeReader(reader)
                    .map(converter::interpret)
                    .orElse(null);
        }
    }
}
