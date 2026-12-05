package com.google.android.exoplayer2.source.dash;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.measurement.internal.a4;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.zzbc;
import defpackage.w;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18295a = 0;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f18297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f18298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f18299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f18300g;

    public i(f1 f1Var, String str, String str2, String str3, long j2, long j3, Bundle bundle) {
        zzbc zzbcVar;
        c0.f(str2);
        c0.f(str3);
        this.f18297d = str2;
        this.f18298e = str3;
        this.f18299f = TextUtils.isEmpty(str) ? null : str;
        this.b = j2;
        this.f18296c = j3;
        if (j3 != 0 && j3 > j2) {
            h0 h0Var = f1Var.f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Event created with reverse previous/current timestamps. appId", h0.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbcVar = new zzbc(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    h0 h0Var2 = f1Var.f21418i;
                    f1.d(h0Var2);
                    h0Var2.f21443g.b("Param name can't be null");
                    it.remove();
                } else {
                    a4 a4Var = f1Var.f21421l;
                    f1.b(a4Var);
                    Object objP0 = a4Var.p0(bundle2.get(next), next);
                    if (objP0 == null) {
                        h0 h0Var3 = f1Var.f21418i;
                        f1.d(h0Var3);
                        h0Var3.f21446j.c("Param value can't be null", f1Var.f21422m.f(next));
                        it.remove();
                    } else {
                        a4 a4Var2 = f1Var.f21421l;
                        f1.b(a4Var2);
                        a4Var2.O(bundle2, next, objP0);
                    }
                }
            }
            zzbcVar = new zzbc(bundle2);
        }
        this.f18300g = zzbcVar;
    }

    public i a(long j2, com.google.android.exoplayer2.source.dash.manifest.m mVar) throws BehindLiveWindowException {
        long j3;
        g gVarC = ((com.google.android.exoplayer2.source.dash.manifest.m) this.f18298e).c();
        g gVarC2 = mVar.c();
        Object obj = this.f18297d;
        Object obj2 = this.f18299f;
        if (gVarC == null) {
            return new i(j2, mVar, (com.google.android.exoplayer2.source.dash.manifest.b) obj2, (com.google.android.exoplayer2.source.chunk.d) obj, this.f18296c, gVarC);
        }
        if (!gVarC.z()) {
            return new i(j2, mVar, (com.google.android.exoplayer2.source.dash.manifest.b) obj2, (com.google.android.exoplayer2.source.chunk.d) obj, this.f18296c, gVarC2);
        }
        long jO = gVarC.o(j2);
        if (jO == 0) {
            return new i(j2, mVar, (com.google.android.exoplayer2.source.dash.manifest.b) obj2, (com.google.android.exoplayer2.source.chunk.d) obj, this.f18296c, gVarC2);
        }
        long jA = gVarC.A();
        long jB = gVarC.b(jA);
        long j4 = jO + jA;
        long j5 = j4 - 1;
        long jE = gVarC.e(j5, j2) + gVarC.b(j5);
        long jA2 = gVarC2.A();
        long jB2 = gVarC2.b(jA2);
        long j6 = this.f18296c;
        if (jE == jB2) {
            j3 = (j4 - jA2) + j6;
        } else {
            if (jE < jB2) {
                throw new BehindLiveWindowException();
            }
            j3 = jB2 < jB ? j6 - (gVarC2.j(jB, j2) - jA) : (gVarC.j(jB2, j2) - jA2) + j6;
        }
        return new i(j2, mVar, (com.google.android.exoplayer2.source.dash.manifest.b) obj2, (com.google.android.exoplayer2.source.chunk.d) obj, j3, gVarC2);
    }

    public long b(long j2) {
        g gVar = (g) this.f18300g;
        long j3 = this.b;
        return (gVar.B(j3, j2) + (gVar.f(j3, j2) + this.f18296c)) - 1;
    }

    public long c(long j2) {
        return ((g) this.f18300g).e(j2 - this.f18296c, this.b) + d(j2);
    }

    public long d(long j2) {
        return ((g) this.f18300g).b(j2 - this.f18296c);
    }

    public i e(f1 f1Var, long j2) {
        return new i(f1Var, (String) this.f18299f, (String) this.f18297d, (String) this.f18298e, this.b, j2, (zzbc) this.f18300g);
    }

    public String toString() {
        switch (this.f18295a) {
            case 1:
                String str = (String) this.f18297d;
                String str2 = (String) this.f18298e;
                return androidx.camera.camera2.internal.l.v(w.w("Event{appId='", str, "', name='", str2, "', params="), String.valueOf((zzbc) this.f18300g), "}");
            default:
                return super.toString();
        }
    }

    public i(f1 f1Var, String str, String str2, String str3, long j2, long j3, zzbc zzbcVar) {
        c0.f(str2);
        c0.f(str3);
        c0.i(zzbcVar);
        this.f18297d = str2;
        this.f18298e = str3;
        this.f18299f = TextUtils.isEmpty(str) ? null : str;
        this.b = j2;
        this.f18296c = j3;
        if (j3 != 0 && j3 > j2) {
            h0 h0Var = f1Var.f21418i;
            f1.d(h0Var);
            h0Var.f21446j.a(h0.z(str2), "Event created with reverse previous/current timestamps. appId, name", h0.z(str3));
        }
        this.f18300g = zzbcVar;
    }

    public i(long j2, com.google.android.exoplayer2.source.dash.manifest.m mVar, com.google.android.exoplayer2.source.dash.manifest.b bVar, com.google.android.exoplayer2.source.chunk.d dVar, long j3, g gVar) {
        this.b = j2;
        this.f18298e = mVar;
        this.f18299f = bVar;
        this.f18296c = j3;
        this.f18297d = dVar;
        this.f18300g = gVar;
    }
}
