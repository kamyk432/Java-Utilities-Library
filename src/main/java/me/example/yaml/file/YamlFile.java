package me.example.yaml.file;

import me.example.optional.Optional;
import me.example.yaml.YamlIO;
import me.example.yaml.value.abs.YamlValue;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public abstract class YamlFile { //unsure make it nonabstract?

    protected final YamlIO yamlIO;
    protected YamlValue yamlRoot;

    public YamlFile(YamlIO yamlIO) {
        this.yamlIO = yamlIO;
    }

    protected abstract String[] createComments();

    protected abstract Optional<YamlValue> createExampleYaml();

    protected abstract YamlValue createDefaultYaml();

    public final void initialize(File file) throws IOException {
        load(file);
        save(file);
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    public void save(File file) throws IOException {
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }

        try (FileWriter fileWriter = new FileWriter(file); BufferedWriter writer = new BufferedWriter(fileWriter)) {
            for (String comment : createComments()) {
                writer.write("# " + comment + "\n");
            }
            Optional<YamlValue> exampleYaml = createExampleYaml();
            if (exampleYaml.isPresent()) {
                for (String exampleRoot : yamlIO.dumpToString(exampleYaml.getOrThrow()).lines().toList()) {
                    writer.write("# " + exampleRoot + "\n");
                }
            }
            writer.write("\n");
            String dumped = yamlIO.dumpToString(yamlRoot);
            writer.write(dumped);
        }
    }

    public void load(File file) throws IOException {
        if (file.exists()) {
            yamlRoot = yamlIO.load(file);
        } else {
            yamlRoot = createDefaultYaml();
        }
    }

    protected final YamlValue getYaml() {
        return yamlRoot;
    }

    protected final void setYaml(YamlValue root) {
        this.yamlRoot = root;
    }
}
