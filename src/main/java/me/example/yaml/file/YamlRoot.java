package me.example.yaml.file;

import me.example.optional.Optional;

// unused
public interface YamlRoot<R extends YamlRoot<R>> {

    default String[] getComments() {
        return new String[0];
    }

    default Optional<R> getExample() {
        return Optional.absent();
    }
}