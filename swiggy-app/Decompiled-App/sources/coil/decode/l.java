package coil.decode;

import com.facebook.internal.x;
import java.io.Closeable;
import okio.BufferedSource;
import okio.e0;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f13135a;
    public final okio.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Closeable f13137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k0 f13139f;

    public l(e0 e0Var, okio.o oVar, String str, Closeable closeable) {
        this.f13135a = e0Var;
        this.b = oVar;
        this.f13136c = str;
        this.f13137d = closeable;
    }

    @Override // coil.decode.m
    public final in.swiggy.android.dovoucher.di.a a() {
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f13138e = true;
        k0 k0Var = this.f13139f;
        if (k0Var != null) {
            coil.util.h.a(k0Var);
        }
        Closeable closeable = this.f13137d;
        if (closeable != null) {
            coil.util.h.a(closeable);
        }
    }

    @Override // coil.decode.m
    public final synchronized BufferedSource d() {
        if (this.f13138e) {
            throw new IllegalStateException("closed");
        }
        return this.f13139f;
    }

    @Override // coil.decode.m
    public final e0 e1() {
        e0 e0Var;
        synchronized (this) {
            if (this.f13138e) {
                throw new IllegalStateException("closed");
            }
            e0Var = this.f13135a;
        }
        return e0Var;
    }

    @Override // coil.decode.m
    public final synchronized BufferedSource source() {
        if (this.f13138e) {
            throw new IllegalStateException("closed");
        }
        k0 k0Var = this.f13139f;
        if (k0Var != null) {
            return k0Var;
        }
        k0 k0VarS = x.s(this.b.source(this.f13135a));
        this.f13139f = k0VarS;
        return k0VarS;
    }
}
