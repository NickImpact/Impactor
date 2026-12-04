package net.impactdev.impactor.api.schedulers;

import net.kyori.adventure.key.Key;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

final class SchedulerServiceImpl implements SchedulerService, SchedulerService.Mutable {

    private final Map<Key, Scheduler> schedulers = new HashMap<>();

    @Override
    public void construct() {}

    @Override
    public void start() {}

    @Override
    public void shutdown() {}

    @Override
    public void register(Scheduler scheduler) {
        this.schedulers.put(scheduler.key(), scheduler);
    }

    @Override
    public Optional<Scheduler> request(Key key) {
        return Optional.ofNullable(this.schedulers.get(key));
    }
}
