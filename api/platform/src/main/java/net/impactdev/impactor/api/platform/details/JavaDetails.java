package net.impactdev.impactor.api.platform.details;

import net.impactdev.impactor.bootstrap.PrettyPrinter;
import net.impactdev.impactor.api.platform.metrics.Metric;

public final class JavaDetails implements PlatformDetail {

    public static final JavaDetails INSTANCE = new JavaDetails();

    public final String version = System.getProperty("java.version");
    public final String vendor = System.getProperty("java.vendor");

    private JavaDetails() {}

    public String version() {
        return this.version;
    }

    public String vendor() {
        return this.vendor;
    }

    @Override
    public String toString() {
        return String.format("Java %s (Vendor: %s)", this.version, this.vendor);
    }

    @Override
    public String name() {
        return "Java";
    }

    @Override
    public void print(PrettyPrinter printer) {
        printer.add("Java: %s (%s)", this.version, this.vendor);
    }
}
