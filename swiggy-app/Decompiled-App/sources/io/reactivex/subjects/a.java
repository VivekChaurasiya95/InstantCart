package io.reactivex.subjects;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.n;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements io.reactivex.disposables.b, io.reactivex.internal.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f86930a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f86931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f86933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f86934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f86935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f86936h;

    public a(n nVar, b bVar) {
        this.f86930a = nVar;
        this.b = bVar;
    }

    public final void a(long j2, Object obj) {
        if (this.f86935g) {
            return;
        }
        if (!this.f86934f) {
            synchronized (this) {
                try {
                    if (this.f86935g) {
                        return;
                    }
                    if (this.f86936h == j2) {
                        return;
                    }
                    if (this.f86932d) {
                        j jVar = this.f86933e;
                        if (jVar == null) {
                            jVar = new j(16);
                            this.f86933e = jVar;
                        }
                        jVar.c(obj);
                        return;
                    }
                    this.f86931c = true;
                    this.f86934f = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        test(obj);
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86935g) {
            return;
        }
        this.f86935g = true;
        this.b.b(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86935g;
    }

    @Override // io.reactivex.functions.d
    public final boolean test(Object obj) {
        return this.f86935g || NotificationLite.accept(obj, this.f86930a);
    }
}
