package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.collection.g f21345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.g f21346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f21347e;

    public b(f1 f1Var) {
        super(f1Var);
        this.f21346d = new androidx.collection.g(0);
        this.f21345c = new androidx.collection.g(0);
    }

    public final void A(long j2, r2 r2Var) {
        if (r2Var == null) {
            zzj().o.b("Not logging ad exposure. No active activity");
            return;
        }
        if (j2 < 1000) {
            zzj().o.c("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j2));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j2);
        a4.W(r2Var, bundle, true);
        w().b0("am", "_xa", bundle);
    }

    public final void B(long j2, String str) {
        if (str == null || str.length() == 0) {
            zzj().f21443g.b("Ad unit id must be a non-empty string");
        } else {
            zzl().E(new p(this, str, j2, 1));
        }
    }

    public final void C(String str, long j2, r2 r2Var) {
        if (r2Var == null) {
            zzj().o.b("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j2 < 1000) {
            zzj().o.c("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j2));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j2);
        a4.W(r2Var, bundle, true);
        w().b0("am", "_xu", bundle);
    }

    public final void D(long j2) {
        androidx.collection.g gVar = this.f21345c;
        Iterator it = ((androidx.collection.c) gVar.keySet()).iterator();
        while (it.hasNext()) {
            gVar.put((String) it.next(), Long.valueOf(j2));
        }
        if (gVar.isEmpty()) {
            return;
        }
        this.f21347e = j2;
    }

    public final void E(long j2, String str) {
        if (str == null || str.length() == 0) {
            zzj().f21443g.b("Ad unit id must be a non-empty string");
        } else {
            zzl().E(new p(this, str, j2, 0));
        }
    }

    public final void z(long j2) {
        r2 r2VarC = x().C(false);
        androidx.collection.g gVar = this.f21345c;
        for (String str : (androidx.collection.c) gVar.keySet()) {
            C(str, j2 - ((Long) gVar.get(str)).longValue(), r2VarC);
        }
        if (!gVar.isEmpty()) {
            A(j2 - this.f21347e, r2VarC);
        }
        D(j2);
    }
}
