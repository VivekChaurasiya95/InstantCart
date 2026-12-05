package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Looper;
import com.payu.threedsui.constants.UIConstant;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18102a;
    public final com.google.android.exoplayer2.util.t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.common.base.q f18103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.common.base.q f18104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.common.base.q f18105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.common.base.q f18106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f18107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f18108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Looper f18109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.g f18110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f18112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final v1 f18113m;
    public final long n;
    public final long o;
    public final i p;
    public final long q;
    public final long r;
    public boolean s;

    public q(Context context, com.google.common.base.q qVar, com.google.common.base.q qVar2) {
        n nVar = new n(context, 2);
        o oVar = new o(0);
        n nVar2 = new n(context, 3);
        p pVar = new p(0);
        this.f18102a = context;
        this.f18103c = qVar;
        this.f18104d = qVar2;
        this.f18105e = nVar;
        this.f18106f = oVar;
        this.f18107g = nVar2;
        this.f18108h = pVar;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        Looper looperMyLooper = Looper.myLooper();
        this.f18109i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.f18110j = com.google.android.exoplayer2.audio.g.f16972g;
        this.f18111k = 1;
        this.f18112l = true;
        this.f18113m = v1.f19777c;
        this.n = 5000L;
        this.o = 15000L;
        this.p = new i(com.google.android.exoplayer2.util.x.D(20L), com.google.android.exoplayer2.util.x.D(500L));
        this.b = com.google.android.exoplayer2.util.t.f19753a;
        this.q = 500L;
        this.r = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
    }

    public final e0 a() {
        com.google.android.exoplayer2.util.c.i(!this.s);
        this.s = true;
        return new e0(this);
    }

    public q(Context context, k kVar) {
        this(context, new m(kVar, 2), new n(context, 4));
    }

    public q(Context context) {
        this(context, new n(context, 0), new n(context, 1));
    }
}
