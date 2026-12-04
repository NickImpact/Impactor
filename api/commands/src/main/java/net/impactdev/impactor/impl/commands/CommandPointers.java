package net.impactdev.impactor.impl.commands;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.pointer.Pointer;

import java.time.Duration;

public interface CommandPointers {

    Pointer<String> COMMAND = Pointer.pointer(String.class, Key.key("impactor:command"));

    Pointer<Duration> DURATION = Pointer.pointer(Duration.class, Key.key("impactor:duration"));

}
