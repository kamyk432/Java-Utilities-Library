package me.example.yaml.file;

import me.example.optional.Optional;
import me.example.reflection.TypeToken;
import me.example.yaml.YamlIO;
import me.example.yaml.adapter.core.YamlAdapterContext;

import java.util.function.Supplier;

// naming of class is pretty bad
// unused
//public class YamlObjectFileImpl<R extends YamlRoot<R>> extends YamlObjectFile<R> {
//
//    private final Supplier<R> rootSupplier;
//
//    protected YamlObjectFileImpl(YamlIO yamlIO, YamlAdapterContext adapterContext, TypeToken<R> token, Supplier<R> root) {
//        super(yamlIO, adapterContext, token);
//        this.rootSupplier = root;
//    }
//
//    @Override
//    protected R createDefaultObject() {
//        return rootSupplier.get();
//    }
//
//    @Override
//    protected Optional<R> createExampleObject() {
//        return ;
//    }
//
//    @Override
//    protected String[] createComments() {
//        return new String[0];
//    }
//}
