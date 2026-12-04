package net.impactdev.impactor.api.scoreboards.display;

import net.impactdev.impactor.api.scoreboards.text.ScoreboardComponent;

/**
 * Represents a policy used to update {@link ScoreboardComponent ScoreboardComponents} a part of a Scoreboard.
 * Individual {@link ScoreboardDisplayable ScoreboardDisplayables} maintain their own policies, such that
 * the scoreboard might be capable of updating content only as necessary, line by line.
 */
public interface UpdatePolicy {

    /**
     * Initializes the policy. This should be a one-time operation
     *
     * @since 6.0.0
     */
    void initialize();

    /**
     * Responsible for closing any resources acquired by the policy.
     *
     * @since 6.0.0
     */
    void shutdown();

}
