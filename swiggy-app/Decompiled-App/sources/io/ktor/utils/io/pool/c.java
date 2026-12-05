package io.ktor.utils.io.pool;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    default void close() {
        dispose();
    }

    void dispose();

    void k1(Object obj);

    Object t0();
}
