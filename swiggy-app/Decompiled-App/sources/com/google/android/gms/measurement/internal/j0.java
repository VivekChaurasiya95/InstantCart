package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21481a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f21483d;

    public j0(h0 h0Var, int i2, boolean z, boolean z2) {
        this.f21483d = h0Var;
        this.f21481a = i2;
        this.b = z;
        this.f21482c = z2;
    }

    public final void a(Object obj, String str, Object obj2) {
        this.f21483d.C(this.f21481a, this.b, this.f21482c, str, obj, obj2, null);
    }

    public final void b(String str) {
        this.f21483d.C(this.f21481a, this.b, this.f21482c, str, null, null, null);
    }

    public final void c(String str, Object obj) {
        this.f21483d.C(this.f21481a, this.b, this.f21482c, str, obj, null, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f21483d.C(this.f21481a, this.b, this.f21482c, str, obj, obj2, obj3);
    }
}
