package net.impactdev.impactor.translations;

import com.google.gson.JsonObject;
import net.kyori.adventure.translation.Translator;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public record LanguageDetails(String id, String name, Locale locale, int progress, List<String> contributors) {

    public static LanguageDetails decode(String id, JsonObject payload) {
        var name = payload.get("name").getAsString();
        var locale = Objects.requireNonNull(Translator.parseLocale(payload.get("id").getAsString()));
        var progress = payload.get("progress").getAsInt();
        List<String> contributors = new ArrayList<>();
        payload.getAsJsonArray("contributors")
                .forEach(element -> {
                    var contributor = element.getAsJsonObject().get("name").getAsString();
                    contributors.add(contributor);
                });

        return new LanguageDetails(id, name, locale, progress, contributors);
    }

}
