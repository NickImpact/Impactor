package net.impactdev.impactor.impl.networking.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public final class JsonMapper {

    public static final Gson NORMAL = new GsonBuilder().disableHtmlEscaping().create();
    public static final Gson PRETTY = new GsonBuilder()
            .disableHtmlEscaping()
            .setPrettyPrinting()
            .create();

}
