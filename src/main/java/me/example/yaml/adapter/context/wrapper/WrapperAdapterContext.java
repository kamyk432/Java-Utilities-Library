package me.example.yaml.adapter.context.wrapper;

import me.example.yaml.adapter.core.YamlAdapterContext;

public class WrapperAdapterContext extends YamlAdapterContext {

    public WrapperAdapterContext() {
        registerAdapters(
                new BooleanAdapter(),
                new ByteAdapter(),
                new ShortAdapter(),
                new IntegerAdapter(),
                new LongAdapter(),
                new DoubleAdapter(),
                new FloatAdapter(),
                new CharacterAdapter()
        );
    }
}
