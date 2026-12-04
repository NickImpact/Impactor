package net.impactdev.impactor.api.text.placeholders;

import net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public final class PlaceholderArguments {

    private final List<String> arguments = new LinkedList<>();
    private int index;

    public PlaceholderArguments(String[] arguments) {
        this.arguments.addAll(Arrays.asList(arguments));
    }

    private PlaceholderArguments() {}

    public static PlaceholderArguments create(ArgumentQueue queue) {
        PlaceholderArguments result = new PlaceholderArguments();
        while(queue.hasNext()) {
            result.arguments.add(queue.pop().value());
        }

        return result;
    }

    public @NotNull String pop() {
        if(this.index >= this.arguments.size()) {
            throw new IllegalStateException("No available element in argument list");
        }

        return this.arguments.get(this.index++);
    }

    public @Nullable String popOrDefault() {
        if(this.index >= this.arguments.size()) {
            return null;
        }

        return this.arguments.get(this.index++);
    }

    public @Nullable String peek() {
        if(this.index >= this.arguments.size()) {
            return null;
        }

        return this.arguments.get(this.index);
    }

    public boolean hasNext() {
        return this.arguments.size() > this.index;
    }

    public void reset() {
        this.index = 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlaceholderArguments that = (PlaceholderArguments) o;
        return Objects.equals(arguments, that.arguments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(arguments);
    }

}
