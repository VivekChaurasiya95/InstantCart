package com.google.android.gms.measurement;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.view.menu.f;
import androidx.collection.g;
import com.google.android.gms.ads.internal.client.o;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.measurement.internal.a1;
import com.google.android.gms.measurement.internal.a4;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.h2;
import com.google.android.gms.measurement.internal.q2;
import com.google.android.gms.measurement.internal.r2;
import com.google.android.gms.measurement.internal.x1;
import com.google.android.gms.measurement.internal.zzok;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f21314a;
    public final x1 b;

    public b(f1 f1Var) {
        c0.i(f1Var);
        this.f21314a = f1Var;
        x1 x1Var = f1Var.p;
        f1.c(x1Var);
        this.b = x1Var;
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final Map zza(String str, String str2, boolean z) {
        x1 x1Var = this.b;
        if (x1Var.zzl().G()) {
            x1Var.zzj().f21443g.b("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (o.a()) {
            x1Var.zzj().f21443g.b("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        a1 a1Var = ((f1) x1Var.b).f21419j;
        f1.d(a1Var);
        a1Var.A(atomicReference, 5000L, "get user properties", new h2(x1Var, atomicReference, str, str2, z, 0));
        List<zzok> list = (List) atomicReference.get();
        if (list == null) {
            x1Var.zzj().f21443g.c("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        g gVar = new g(list.size());
        for (zzok zzokVar : list) {
            Object objA = zzokVar.a();
            if (objA != null) {
                gVar.put(zzokVar.b, objA);
            }
        }
        return gVar;
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final void zzb(String str, String str2, Bundle bundle) {
        x1 x1Var = this.b;
        ((f1) x1Var.b).n.getClass();
        x1Var.O(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final void zzc(String str) {
        f1 f1Var = this.f21314a;
        com.google.android.gms.measurement.internal.b bVarH = f1Var.h();
        f1Var.n.getClass();
        bVarH.E(SystemClock.elapsedRealtime(), str);
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final String zzf() {
        return (String) this.b.f21711h.get();
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final String zzg() {
        q2 q2Var = ((f1) this.b.b).o;
        f1.c(q2Var);
        r2 r2Var = q2Var.f21576d;
        if (r2Var != null) {
            return r2Var.b;
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final String zzh() {
        q2 q2Var = ((f1) this.b.b).o;
        f1.c(q2Var);
        r2 r2Var = q2Var.f21576d;
        if (r2Var != null) {
            return r2Var.f21603a;
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final String zzi() {
        return (String) this.b.f21711h.get();
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final void zzb(String str) {
        f1 f1Var = this.f21314a;
        com.google.android.gms.measurement.internal.b bVarH = f1Var.h();
        f1Var.n.getClass();
        bVarH.B(SystemClock.elapsedRealtime(), str);
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final long zza() {
        a4 a4Var = this.f21314a.f21421l;
        f1.b(a4Var);
        return a4Var.G0();
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final void zza(Bundle bundle) {
        x1 x1Var = this.b;
        ((f1) x1Var.b).n.getClass();
        x1Var.Z(bundle, System.currentTimeMillis());
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final void zza(String str, String str2, Bundle bundle) {
        x1 x1Var = this.f21314a.p;
        f1.c(x1Var);
        x1Var.M(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final List zza(String str, String str2) {
        x1 x1Var = this.b;
        if (x1Var.zzl().G()) {
            x1Var.zzj().f21443g.b("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (o.a()) {
            x1Var.zzj().f21443g.b("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        a1 a1Var = ((f1) x1Var.b).f21419j;
        f1.d(a1Var);
        a1Var.A(atomicReference, 5000L, "get conditional user properties", new f(x1Var, atomicReference, str, str2, 5));
        List list = (List) atomicReference.get();
        if (list == null) {
            x1Var.zzj().f21443g.c("Timed out waiting for get conditional user properties", null);
            return new ArrayList();
        }
        return a4.q0(list);
    }

    @Override // com.google.android.gms.measurement.internal.m2
    public final int zza(String str) {
        c0.f(str);
        return 25;
    }
}
