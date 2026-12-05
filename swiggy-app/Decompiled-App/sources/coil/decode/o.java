package coil.decode;

import java.io.File;
import okio.BufferedSource;
import okio.e0;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dovoucher.di.a f13141a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BufferedSource f13142c;

    public o(BufferedSource bufferedSource, File file, in.swiggy.android.dovoucher.di.a aVar) {
        this.f13141a = aVar;
        this.f13142c = bufferedSource;
        if (file.isDirectory()) {
            return;
        }
        com.google.gson.internal.c.t("cacheDirectory must be a directory.");
        throw null;
    }

    @Override // coil.decode.m
    public final in.swiggy.android.dovoucher.di.a a() {
        return this.f13141a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.b = true;
        BufferedSource bufferedSource = this.f13142c;
        if (bufferedSource != null) {
            coil.util.h.a(bufferedSource);
        }
    }

    @Override // coil.decode.m
    public final BufferedSource d() {
        return source();
    }

    @Override // coil.decode.m
    public final synchronized e0 e1() {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        return null;
    }

    @Override // coil.decode.m
    public final synchronized BufferedSource source() {
        BufferedSource bufferedSource;
        try {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            bufferedSource = this.f13142c;
            if (bufferedSource == null) {
                okio.n nVar = okio.o.Companion;
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bufferedSource;
    }
}
