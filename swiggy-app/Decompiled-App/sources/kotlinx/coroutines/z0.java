package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z0 extends z implements Closeable, AutoCloseable {
    static {
        z.Key.getClass();
    }

    public abstract Executor U();
}
