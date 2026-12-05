package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f2544a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f2546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f2548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2550h = Long.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2551i = androidx.compose.runtime.t.p(Boolean.TRUE);

    public h(Object obj, x1 x1Var, o oVar, long j2, Object obj2, long j3, Function0 function0) {
        this.f2544a = x1Var;
        this.b = obj2;
        this.f2545c = j3;
        this.f2546d = function0;
        this.f2547e = androidx.compose.runtime.t.p(obj);
        this.f2548f = c.c(oVar);
        this.f2549g = j2;
    }

    public final void a() {
        ((w2) this.f2551i).setValue(Boolean.FALSE);
        this.f2546d.invoke();
    }

    public final Object b() {
        return this.f2544a.b.invoke(this.f2548f);
    }
}
