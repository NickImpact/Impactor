package net.impactdev.impactor.modules.text;

import com.google.auto.service.AutoService;
import net.impactdev.impactor.api.text.ComponentProcessor;
import net.impactdev.impactor.api.text.placeholders.PlaceholderParser;
import net.impactdev.impactor.api.text.placeholders.PlaceholderService;
import net.impactdev.impactor.api.text.placeholders.events.PlaceholderServiceEvents;
import net.impactdev.impactor.api.text.placeholders.events.RegisterComponentModifiersEvent;
import net.impactdev.impactor.api.text.placeholders.events.RegisterPlaceholdersEvent;
import net.impactdev.impactor.api.text.placeholders.modifiers.ComponentModifier;
import net.impactdev.impactor.translations.TranslationManager;
import net.impactdev.impactor.bootstrap.ImpactorLauncher;
import net.impactdev.impactor.modules.ImpactorModule;
import net.impactdev.impactor.modules.text.placeholders.ImpactorPlaceholderService;
import net.impactdev.impactor.modules.text.placeholders.processors.ComponentProcessorFactory;
import net.impactdev.impactor.modules.text.translations.ImpactorTranslationManager;
import net.impactdev.impactor.modules.text.translations.ImpactorTranslationResolver;
import net.kyori.adventure.key.Key;

import java.util.Map;

@AutoService(ImpactorModule.class)
public final class TextModule implements ImpactorModule {

    private final ImpactorPlaceholderService service = new ImpactorPlaceholderService();

    @Override
    public void construct(ImpactorLauncher launcher, Registries registries) {
        registries.builders().register(TranslationManager.Builder.class, ImpactorTranslationManager.ManagerBuilder::new);
        registries.factories().register(TranslationResolver.Factory.class, new ImpactorTranslationResolver.Factory());

        registries.services().register(PlaceholderService.class, this.service);
        registries.factories().register(ComponentProcessor.Factory.class, new ComponentProcessorFactory());
    }

    @Override
    public void initialize(ImpactorLauncher launcher) {
        var placeholders = new RegisterPlaceholdersEvent() {
            @Override
            public RegisterPlaceholdersEvent register(Map<Key, PlaceholderParser> parsers) {
                parsers.forEach(TextModule.this.service::registerParser);
                return this;
            }
        };
        PlaceholderServiceEvents.REGISTER_PLACEHOLDERS.publish(placeholders);

        var modifiers = new RegisterComponentModifiersEvent() {
            @Override
            public RegisterComponentModifiersEvent register(Map<Character, ComponentModifier> modifiers) {
                modifiers.forEach(TextModule.this.service::registerModifier);
                return this;
            }
        };
        PlaceholderServiceEvents.REGISTER_MODIFIERS.publish(modifiers);
    }

    @Override
    public void shutdown() {

    }

}
