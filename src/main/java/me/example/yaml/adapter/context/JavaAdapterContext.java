package me.example.yaml.adapter.context;

import me.example.yaml.adapter.context.collection.CollectionAdapterContext;
import me.example.yaml.adapter.context.other.StringAdapter;
import me.example.yaml.adapter.context.other.UUIDAdapter;
import me.example.yaml.adapter.context.other.WeightedValueAdapter;
import me.example.yaml.adapter.context.primitive.PrimitiveAdapterContext;
import me.example.yaml.adapter.context.wrapper.WrapperAdapterContext;
import me.example.yaml.adapter.core.YamlAdapterContext;

public class JavaAdapterContext extends YamlAdapterContext {

    public JavaAdapterContext() {
        registerAdapters(
                // contexts
                new WrapperAdapterContext(),
                new PrimitiveAdapterContext(),
                new CollectionAdapterContext(),
                // single adapters
                new StringAdapter(),
                new UUIDAdapter(),
                new WeightedValueAdapter()
        );
    }

}
