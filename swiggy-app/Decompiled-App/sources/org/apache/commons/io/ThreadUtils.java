package org.apache.commons.io;

import j$.time.Duration;
import j$.time.Instant;

/* JADX INFO: loaded from: classes8.dex */
public final class ThreadUtils {
    private static int getNanosOfMilli(Duration duration) {
        return duration.getNano() % 1000000;
    }

    public static void sleep(Duration duration) throws InterruptedException {
        Instant instantPlus = Instant.now().plus(duration);
        do {
            Thread.sleep(duration.toMillis(), getNanosOfMilli(duration));
            duration = Duration.between(Instant.now(), instantPlus);
        } while (!duration.isNegative());
    }
}
