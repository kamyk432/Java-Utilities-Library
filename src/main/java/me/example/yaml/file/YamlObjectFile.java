package me.example.yaml.file;

import me.example.optional.Optional;
import me.example.reflection.TypeToken;
import me.example.yaml.YamlIO;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.value.abs.YamlValue;

import java.io.File;
import java.io.IOException;

public abstract class YamlObjectFile<T> extends YamlFile {

    protected final YamlAdapterContext adapterContext;
    protected final TypeToken<T> token;
    protected T objectRoot;

    protected YamlObjectFile(YamlIO yamlIO, YamlAdapterContext adapterContext, TypeToken<T> token) {
        super(yamlIO);
        this.adapterContext = adapterContext;
        this.token = token;
    }


    protected abstract T createDefaultObject();

    protected abstract Optional<T> createExampleObject();

    @Override
    protected final YamlValue createDefaultYaml() {
        return adapterContext.serialize(createDefaultObject(), token);
    }

    @Override
    protected final Optional<YamlValue> createExampleYaml() {
        return createExampleObject().map(obj -> adapterContext.serialize(obj, token));
    }

    @Override
    public void save(File file) throws IOException {
        setYaml(adapterContext.serialize(objectRoot, token));
        super.save(file);
    }
    @Override
    public void load(File file) throws IOException {
        super.load(file);
        objectRoot = adapterContext.deserialize(getYaml(), token);
    }

    public T getObject() {
        return objectRoot;
    }

    public void setObject(T root) {
        this.objectRoot = root;
    }
//    public static <R extends YamlRoot<R>> YamlObjectFile<R> ofRoot(YamlIO yamlIO, YamlAdapterContext adapterContext, TypeToken<R> token, Supplier<R> root) {
//        return new YamlObjectFile<>(yamlIO, adapterContext, token) {
//            @Override
//            protected R createDefaultObject() {
//                return root.get();
//            }
//
//            @Override
//            protected Optional<R> createExampleObject() {
//                return ;
//            }
//
//            @Override
//            protected String[] createComments() {
//                return new String[0];
//            }
//        }
//    }

}
