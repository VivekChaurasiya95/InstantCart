package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class g2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f21433a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f21434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f21435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f21436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f21437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f21438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x1 f21439h;

    public g2(x1 x1Var, String str, String str2, long j2, Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.f21433a = str;
        this.b = str2;
        this.f21434c = j2;
        this.f21435d = bundle;
        this.f21436e = z;
        this.f21437f = z2;
        this.f21438g = z3;
        this.f21439h = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21439h.L(this.f21433a, this.b, this.f21434c, this.f21435d, this.f21436e, this.f21437f, this.f21438g);
    }
}
