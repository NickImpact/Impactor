package net.impactdev.impactor.translations;

import org.jspecify.annotations.NonNull;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class LimitedInputStream extends FilterInputStream implements AutoCloseable {

    private final long limit;
    private long read = 0;

    /**
     *
     * @param in
     * @param limit
     * @since 6.0.0
     */
    public LimitedInputStream(InputStream in, long limit) {
        super(in);
        this.limit = limit;
    }

    private void validate() throws IOException {
        if (this.read >= this.limit) {
            throw new IOException("Limit reached");
        }
    }

    @Override
    public int read() throws IOException {
        int result = super.read();
        if (result != -1) {
            this.read++;
            this.validate();
        }

        return result;
    }

    @Override
    public int read(byte @NonNull [] b, int off, int len) throws IOException {
        int result = super.read(b, off, len);
        if (result != -1) {
            this.read += result;
            this.validate();
        }

        return result;
    }
}
