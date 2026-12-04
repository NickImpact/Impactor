package net.impactdev.impactor.api.scoreboards.text;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;

import java.util.List;

/**
 *
 * @since 5.0.0
 */
public interface ScoreboardComponent {

    /**
     *
     *
     * @param audience The audience the component should be resolved in reference to
     * @return
     * @since 6.0.0
     */
    Component resolve(Audience audience);

    /**
     *
     *
     * @return
     * @since 5.0.0
     */
    List<ComponentElement> elements();

}
