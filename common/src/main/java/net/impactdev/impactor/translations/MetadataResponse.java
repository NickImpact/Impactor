package net.impactdev.impactor.translations;

import java.util.Set;

public record MetadataResponse(long age, Set<LanguageDetails> languages) { }
