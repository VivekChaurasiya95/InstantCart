package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzdt;
import com.google.android.gms.internal.measurement.zzir;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class f1 implements p1 {
    public static volatile f1 I;
    public volatile Boolean A;
    public final Boolean B;
    public final Boolean C;
    public volatile boolean D;
    public int E;
    public int F;
    public final long H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21411a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f21414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.client.o f21415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f21416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f21417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h0 f21418i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a1 f21419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i3 f21420k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a4 f21421l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g0 f21422m;
    public final com.google.android.gms.common.util.c n;
    public final q2 o;
    public final x1 p;
    public final b q;
    public final n2 r;
    public final String s;
    public f0 t;
    public u2 u;
    public q v;
    public d0 w;
    public Boolean y;
    public long z;
    public boolean x = false;
    public final AtomicInteger G = new AtomicInteger(0);

    public f1(v1 v1Var) {
        Bundle bundle;
        boolean z = false;
        Context context = v1Var.f21681a;
        com.google.android.gms.ads.internal.client.o oVar = new com.google.android.gms.ads.internal.client.o(3);
        this.f21415f = oVar;
        r1.f21602e = oVar;
        this.f21411a = context;
        this.b = v1Var.b;
        this.f21412c = v1Var.f21682c;
        this.f21413d = v1Var.f21683d;
        this.f21414e = v1Var.f21687h;
        this.A = v1Var.f21684e;
        this.s = v1Var.f21689j;
        this.D = true;
        zzdt zzdtVar = v1Var.f21686g;
        if (zzdtVar != null && (bundle = zzdtVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzdtVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        zzir.zzb(context);
        this.n = com.google.android.gms.common.util.c.f20892a;
        Long l2 = v1Var.f21688i;
        this.H = l2 != null ? l2.longValue() : System.currentTimeMillis();
        f fVar = new f(this);
        fVar.f21407e = new com.google.android.gms.ads.internal.client.k(4);
        this.f21416g = fVar;
        q0 q0Var = new q0(this);
        q0Var.x();
        this.f21417h = q0Var;
        h0 h0Var = new h0(this);
        h0Var.x();
        this.f21418i = h0Var;
        a4 a4Var = new a4(this);
        a4Var.x();
        this.f21421l = a4Var;
        this.f21422m = new g0(new u0(this, 2));
        this.q = new b(this);
        q2 q2Var = new q2(this);
        q2Var.A();
        this.o = q2Var;
        x1 x1Var = new x1(this);
        x1Var.A();
        this.p = x1Var;
        i3 i3Var = new i3(this);
        i3Var.A();
        this.f21420k = i3Var;
        n2 n2Var = new n2(this);
        n2Var.x();
        this.r = n2Var;
        a1 a1Var = new a1(this);
        a1Var.x();
        this.f21419j = a1Var;
        zzdt zzdtVar2 = v1Var.f21686g;
        boolean z2 = (zzdtVar2 == null || zzdtVar2.zzb == 0) ? false : true;
        if (context.getApplicationContext() instanceof Application) {
            c(x1Var);
            f1 f1Var = (f1) x1Var.b;
            if (f1Var.f21411a.getApplicationContext() instanceof Application) {
                Application application = (Application) f1Var.f21411a.getApplicationContext();
                if (x1Var.f21707d == null) {
                    x1Var.f21707d = new k2(x1Var);
                }
                if (!z2) {
                    application.unregisterActivityLifecycleCallbacks(x1Var.f21707d);
                    application.registerActivityLifecycleCallbacks(x1Var.f21707d);
                    x1Var.zzj().o.b("Registered activity lifecycle callback");
                }
            }
        } else {
            d(h0Var);
            h0Var.f21446j.b("Application context is not an Application");
        }
        a1Var.E(new com.google.common.util.concurrent.h(this, v1Var, z, 11));
    }

    public static f1 a(Context context, zzdt zzdtVar, Long l2) {
        Bundle bundle;
        if (zzdtVar != null && (zzdtVar.zze == null || zzdtVar.zzf == null)) {
            zzdtVar = new zzdt(zzdtVar.zza, zzdtVar.zzb, zzdtVar.zzc, zzdtVar.zzd, null, null, zzdtVar.zzg, null);
        }
        com.google.android.gms.common.internal.c0.i(context);
        com.google.android.gms.common.internal.c0.i(context.getApplicationContext());
        if (I == null) {
            synchronized (f1.class) {
                try {
                    if (I == null) {
                        I = new f1(new v1(context, zzdtVar, l2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (zzdtVar != null && (bundle = zzdtVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            com.google.android.gms.common.internal.c0.i(I);
            I.A = Boolean.valueOf(zzdtVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        com.google.android.gms.common.internal.c0.i(I);
        return I;
    }

    public static void b(androidx.compose.animation.core.v1 v1Var) {
        if (v1Var != null) {
            return;
        }
        defpackage.e.f("Component not created");
    }

    public static void c(y yVar) {
        if (yVar == null) {
            defpackage.e.f("Component not created");
        } else {
            if (yVar.f21721c) {
                return;
            }
            defpackage.e.f("Component not initialized: ".concat(String.valueOf(yVar.getClass())));
        }
    }

    public static void d(o1 o1Var) {
        if (o1Var == null) {
            defpackage.e.f("Component not created");
        } else {
            if (o1Var.f21545c) {
                return;
            }
            defpackage.e.f("Component not initialized: ".concat(String.valueOf(o1Var.getClass())));
        }
    }

    public final boolean e() {
        return g() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    public final boolean f() {
        a4 a4Var;
        boolean z;
        String strD;
        d0 d0VarJ;
        boolean z2;
        if (!this.x) {
            defpackage.e.f("AppMeasurement is not initialized");
            return false;
        }
        a1 a1Var = this.f21419j;
        d(a1Var);
        a1Var.v();
        Boolean bool = this.y;
        com.google.android.gms.common.util.c cVar = this.n;
        if (bool == null || this.z == 0) {
            cVar.getClass();
            this.z = SystemClock.elapsedRealtime();
            a4Var = this.f21421l;
            b(a4Var);
            if (a4Var.y0("android.permission.INTERNET") || !a4Var.y0("android.permission.ACCESS_NETWORK_STATE")) {
                z = false;
            } else {
                Context context = this.f21411a;
                if (com.google.android.gms.common.wrappers.c.a(context).d() || this.f21416g.A() || (a4.d0(context) && a4.n0(context))) {
                    z = true;
                } else {
                    z = false;
                }
            }
            this.y = Boolean.valueOf(z);
            if (z) {
                strD = j().D();
                d0VarJ = j();
                d0VarJ.z();
                if (!a4Var.h0(strD, d0VarJ.n)) {
                    d0 d0VarJ2 = j();
                    d0VarJ2.z();
                    z2 = TextUtils.isEmpty(d0VarJ2.n) ? false : true;
                }
                this.y = Boolean.valueOf(z2);
            }
        } else if (!bool.booleanValue()) {
            cVar.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.z) > 1000) {
                cVar.getClass();
                this.z = SystemClock.elapsedRealtime();
                a4Var = this.f21421l;
                b(a4Var);
                if (a4Var.y0("android.permission.INTERNET")) {
                    z = false;
                } else {
                    z = false;
                }
                this.y = Boolean.valueOf(z);
                if (z) {
                    strD = j().D();
                    d0VarJ = j();
                    d0VarJ.z();
                    if (!a4Var.h0(strD, d0VarJ.n)) {
                        d0 d0VarJ3 = j();
                        d0VarJ3.z();
                        if (TextUtils.isEmpty(d0VarJ3.n)) {
                        }
                    }
                    this.y = Boolean.valueOf(z2);
                }
            }
        }
        return this.y.booleanValue();
    }

    public final int g() {
        a1 a1Var = this.f21419j;
        d(a1Var);
        a1Var.v();
        Boolean boolG = this.f21416g.G("firebase_analytics_collection_deactivated");
        if (boolG != null && boolG.booleanValue()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        a1 a1Var2 = this.f21419j;
        d(a1Var2);
        a1Var2.v();
        if (!this.D) {
            return 8;
        }
        q0 q0Var = this.f21417h;
        b(q0Var);
        q0Var.v();
        Boolean boolValueOf = q0Var.E().contains("measurement_enabled") ? Boolean.valueOf(q0Var.E().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        Boolean boolG2 = this.f21416g.G("firebase_analytics_collection_enabled");
        if (boolG2 != null) {
            return boolG2.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    public final b h() {
        b bVar = this.q;
        if (bVar != null) {
            return bVar;
        }
        defpackage.e.f("Component not created");
        return null;
    }

    public final q i() {
        d(this.v);
        return this.v;
    }

    public final d0 j() {
        c(this.w);
        return this.w;
    }

    public final f0 k() {
        c(this.t);
        return this.t;
    }

    public final g0 l() {
        return this.f21422m;
    }

    public final u2 m() {
        c(this.u);
        return this.u;
    }

    public final void n() {
        b(this.f21421l);
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public final Context zza() {
        return this.f21411a;
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public final com.google.android.gms.common.util.b zzb() {
        return this.n;
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public final com.google.android.gms.ads.internal.client.o zzd() {
        return this.f21415f;
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public final h0 zzj() {
        h0 h0Var = this.f21418i;
        d(h0Var);
        return h0Var;
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public final a1 zzl() {
        a1 a1Var = this.f21419j;
        d(a1Var);
        return a1Var;
    }
}
