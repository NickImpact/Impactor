package net.impactdev.impactor.translations;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

final class TranslationClient implements AutoCloseable {

    private final OkHttpClient client = new OkHttpClient.Builder()
            .callTimeout(15, TimeUnit.SECONDS)
            .build();

    Response request(Request request) throws Exception {
        Response response = this.client.newCall(request).execute();
        if (!response.isSuccessful()) {
            response.close();
            throw new Exception("Unexpected code " + response);
        }

        return response;
    }

    void shutdown() {
        var executor = this.client.dispatcher().executorService();
        executor.shutdown();

        try {
            this.client.connectionPool().evictAll();
            Optional.ofNullable(this.client.cache()).ifPresent(cache -> {
                try {
                    cache.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                // TODO - Attach means of reporting the stuck thread
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws Exception {
        this.client.dispatcher().executorService().shutdown();
        this.client.connectionPool().evictAll();
        Optional.ofNullable(this.client.cache()).ifPresent(cache -> {
            try {
                cache.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
