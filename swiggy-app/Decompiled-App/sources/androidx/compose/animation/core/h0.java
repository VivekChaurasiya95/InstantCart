package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2552a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1 f2553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f1 f2555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f2559i;

    public h0(i0 i0Var, Object obj, Object obj2, x1 x1Var, f0 f0Var) {
        this.f2559i = i0Var;
        this.f2552a = obj;
        this.b = obj2;
        this.f2553c = x1Var;
        this.f2554d = androidx.compose.runtime.t.p(obj);
        this.f2555e = new f1(f0Var, x1Var, this.f2552a, this.b, null);
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return ((w2) this.f2554d).getValue();
    }
}
