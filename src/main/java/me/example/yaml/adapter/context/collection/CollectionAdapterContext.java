package me.example.yaml.adapter.context.collection;

import me.example.yaml.adapter.core.YamlAdapterContext;

public class CollectionAdapterContext extends YamlAdapterContext {

    public CollectionAdapterContext() {
        this.registerAdapters(
                new ArrayListAdapter(),
                new ListAdapter(),
                new HashMapAdapter(),
                new MapAdapter(),
                new HashSetAdapter(),
                new SetAdapter()
        );
    }
}
