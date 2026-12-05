package io.ktor.http.cio.internals;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.ktor.utils.io.pool.c f86184a;

    static {
        String property = System.getProperty("ktor.internal.cio.disable.chararray.pooling");
        f86184a = property != null ? Boolean.parseBoolean(property) : false ? new d() : new io.ktor.http.cio.d(4096, 2);
    }
}
