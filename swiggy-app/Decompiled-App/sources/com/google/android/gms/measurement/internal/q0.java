package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends o1 {
    public static final Pair B = new Pair("", 0L);
    public final androidx.appcompat.view.f A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f21564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f21565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f21566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.bumptech.glide.load.engine.cache.e f21567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.s f21568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.r1 f21569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f21570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f21571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f21572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.s f21573m;
    public final s0 n;
    public final androidx.compose.foundation.lazy.layout.r1 o;
    public final androidx.appcompat.view.f p;
    public final s0 q;
    public final com.google.android.exoplayer2.util.s r;
    public final com.google.android.exoplayer2.util.s s;
    public boolean t;
    public final s0 u;
    public final s0 v;
    public final com.google.android.exoplayer2.util.s w;
    public final androidx.compose.foundation.lazy.layout.r1 x;
    public final androidx.compose.foundation.lazy.layout.r1 y;
    public final com.google.android.exoplayer2.util.s z;

    public q0(f1 f1Var) {
        super(f1Var);
        this.f21565e = new Object();
        this.f21573m = new com.google.android.exoplayer2.util.s(this, "session_timeout", 1800000L);
        this.n = new s0(this, "start_new_session", true);
        this.r = new com.google.android.exoplayer2.util.s(this, "last_pause_time", 0L);
        this.s = new com.google.android.exoplayer2.util.s(this, "session_id", 0L);
        this.o = new androidx.compose.foundation.lazy.layout.r1(this, "non_personalized_ads");
        this.p = new androidx.appcompat.view.f(this, "last_received_uri_timestamps_by_source");
        this.q = new s0(this, "allow_remote_dynamite", false);
        this.f21568h = new com.google.android.exoplayer2.util.s(this, "first_open_time", 0L);
        com.google.android.gms.common.internal.c0.f("app_install_time");
        this.f21569i = new androidx.compose.foundation.lazy.layout.r1(this, "app_instance_id");
        this.u = new s0(this, "app_backgrounded", false);
        this.v = new s0(this, "deep_link_retrieval_complete", false);
        this.w = new com.google.android.exoplayer2.util.s(this, "deep_link_retrieval_attempts", 0L);
        this.x = new androidx.compose.foundation.lazy.layout.r1(this, "firebase_feature_rollouts");
        this.y = new androidx.compose.foundation.lazy.layout.r1(this, "deferred_attribution_cache");
        this.z = new com.google.android.exoplayer2.util.s(this, "deferred_attribution_cache_timestamp", 0L);
        this.A = new androidx.appcompat.view.f(this, "default_event_parameters");
    }

    public final boolean A(int i2) {
        return q1.h(i2, E().getInt("consent_source", 100));
    }

    public final boolean B(long j2) {
        return j2 - this.f21573m.f() > this.r.f();
    }

    public final void C(boolean z) {
        v();
        zzj().o.c("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = E().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final SharedPreferences D() {
        v();
        w();
        if (this.f21566f == null) {
            synchronized (this.f21565e) {
                try {
                    if (this.f21566f == null) {
                        String str = ((f1) this.b).f21411a.getPackageName() + "_preferences";
                        zzj().o.c("Default prefs file", str);
                        this.f21566f = ((f1) this.b).f21411a.getSharedPreferences(str, 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f21566f;
    }

    public final SharedPreferences E() {
        v();
        w();
        com.google.android.gms.common.internal.c0.i(this.f21564d);
        return this.f21564d;
    }

    public final SparseArray F() {
        Bundle bundleJ0 = this.p.j0();
        if (bundleJ0 == null) {
            return new SparseArray();
        }
        int[] intArray = bundleJ0.getIntArray("uriSources");
        long[] longArray = bundleJ0.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            zzj().f21443g.b("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i2 = 0; i2 < intArray.length; i2++) {
            sparseArray.put(intArray[i2], Long.valueOf(longArray[i2]));
        }
        return sparseArray;
    }

    public final q1 G() {
        v();
        return q1.e(E().getInt("consent_source", 100), E().getString("consent_settings", "G1"));
    }

    @Override // com.google.android.gms.measurement.internal.o1
    public final boolean y() {
        return true;
    }

    public final void z(SparseArray sparseArray) {
        int[] iArr = new int[sparseArray.size()];
        long[] jArr = new long[sparseArray.size()];
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            iArr[i2] = sparseArray.keyAt(i2);
            jArr[i2] = ((Long) sparseArray.valueAt(i2)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        this.p.k0(bundle);
    }
}
