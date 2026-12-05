package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.os.Handler;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.newrelic.agent.android.util.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final ImmutableList n = ImmutableList.n(5400000L, 3300000L, 2000000L, 1300000L, 760000L);
    public static final ImmutableList o = ImmutableList.n(1700000L, 820000L, 450000L, 180000L, 130000L);
    public static final ImmutableList p;
    public static final ImmutableList q;
    public static final ImmutableList r;
    public static final ImmutableList s;
    public static q t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap f19646a;
    public final com.google.android.exoplayer2.text.pgs.c b = new com.google.android.exoplayer2.text.pgs.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n0 f19647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.t f19648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f19651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f19652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f19654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f19655k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f19656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f19657m;

    static {
        Long lValueOf = Long.valueOf(Constants.Network.MAX_PAYLOAD_SIZE);
        p = ImmutableList.n(2300000L, 1300000L, lValueOf, 820000L, 570000L);
        q = ImmutableList.n(3400000L, 2000000L, 1400000L, lValueOf, 620000L);
        r = ImmutableList.n(7500000L, 5200000L, 3700000L, 1800000L, 1100000L);
        s = ImmutableList.n(3300000L, 1900000L, 1700000L, 1500000L, 1200000L);
    }

    public q(Context context, HashMap map, int i2, com.google.android.exoplayer2.util.t tVar, boolean z) {
        com.google.android.exoplayer2.util.r rVar;
        int i3;
        this.f19646a = ImmutableMap.c(map);
        this.f19647c = new n0(i2);
        this.f19648d = tVar;
        this.f19649e = z;
        if (context == null) {
            this.f19653i = 0;
            this.f19656l = a(0);
            return;
        }
        synchronized (com.google.android.exoplayer2.util.r.class) {
            try {
                if (com.google.android.exoplayer2.util.r.f19743e == null) {
                    com.google.android.exoplayer2.util.r.f19743e = new com.google.android.exoplayer2.util.r(context);
                }
                rVar = com.google.android.exoplayer2.util.r.f19743e;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (rVar.f19748d) {
            i3 = rVar.f19746a;
        }
        this.f19653i = i3;
        this.f19656l = a(i3);
        o oVar = new o(this);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = (CopyOnWriteArrayList) rVar.f19747c;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(oVar));
        ((Handler) rVar.b).post(new androidx.work.impl.utils.c(16, rVar, oVar));
    }

    public final long a(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        ImmutableMap immutableMap = this.f19646a;
        Long lValueOf = (Long) immutableMap.get(numValueOf);
        if (lValueOf == null) {
            lValueOf = (Long) immutableMap.get(0);
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(Constants.Network.MAX_PAYLOAD_SIZE);
        }
        return lValueOf.longValue();
    }

    public final void b(int i2, long j2, long j3) {
        int i3;
        long j4;
        long j5;
        if (i2 == 0 && j2 == 0 && j3 == this.f19657m) {
            return;
        }
        this.f19657m = j3;
        for (c cVar : (CopyOnWriteArrayList) this.b.b) {
            if (cVar.f19493c) {
                i3 = i2;
                j4 = j2;
                j5 = j3;
            } else {
                i3 = i2;
                j4 = j2;
                j5 = j3;
                cVar.f19492a.post(new com.google.android.exoplayer2.audio.l(cVar, i3, j4, j5, 1));
            }
            i2 = i3;
            j2 = j4;
            j3 = j5;
        }
    }
}
