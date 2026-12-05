package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzgn;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzgn.zzk f21618a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f21619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u3 f21621e;

    public s3(u3 u3Var) {
        this.f21621e = u3Var;
    }

    public final void a(zzgn.zzk zzkVar) {
        com.google.android.gms.common.internal.c0.i(zzkVar);
        this.f21618a = zzkVar;
    }

    public final boolean b(zzgn.zzf zzfVar, long j2) {
        com.google.android.gms.common.internal.c0.i(zzfVar);
        if (this.f21619c == null) {
            this.f21619c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.f21619c.isEmpty() || ((((zzgn.zzf) this.f21619c.get(0)).zzd() / 1000) / 60) / 60 == ((zzfVar.zzd() / 1000) / 60) / 60) {
            long jZzcb = this.f21620d + ((long) zzfVar.zzcb());
            u3 u3Var = this.f21621e;
            u3Var.M();
            if (jZzcb < Math.max(0, ((Integer) t.f21630j.a(null)).intValue())) {
                this.f21620d = jZzcb;
                this.f21619c.add(zzfVar);
                this.b.add(Long.valueOf(j2));
                int size = this.f21619c.size();
                u3Var.M();
                if (size < Math.max(1, ((Integer) t.f21631k.a(null)).intValue())) {
                    return true;
                }
            }
        }
        return false;
    }
}
