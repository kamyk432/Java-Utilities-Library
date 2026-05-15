package me.example.yaml.adapter.context.primitive;

import me.example.yaml.adapter.core.YamlAdapterContext;

public class PrimitiveAdapterContext extends YamlAdapterContext {

    public PrimitiveAdapterContext() {
        registerAdapters(
                new BooleanPrimitiveAdapter(),
                new BytePrimitiveAdapter(),
                new ShortPrimitiveAdapter(),
                new IntPrimitiveAdapter(),
                new LongPrimitiveAdapter(),
                new DoublePrimitiveAdapter(),
                new FloatPrimitiveAdapter(),
                new CharPrimitiveAdapter()
        );
    }
}
