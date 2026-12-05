package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzs;
import com.google.android.gms.internal.measurement.zzv;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.EnumMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements zzv, z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21427a;
    public final Object b;

    public g(Context context) {
        this.f21427a = 7;
        com.google.android.gms.common.internal.c0.i(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.c0.i(applicationContext);
        this.b = applicationContext;
    }

    public static g a(String str) {
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        if (str.length() >= zzjc$zza.values().length) {
            int i2 = 0;
            if (str.charAt(0) == '1') {
                zzjc$zza[] zzjc_zzaArrValues = zzjc$zza.values();
                int length = zzjc_zzaArrValues.length;
                int i3 = 1;
                while (i2 < length) {
                    enumMap.put(zzjc_zzaArrValues[i2], zzal.zza(str.charAt(i3)));
                    i2++;
                    i3++;
                }
                return new g(enumMap);
            }
        }
        return new g();
    }

    public static g f(String str) {
        return new g((TextUtils.isEmpty(str) || str.length() > 1) ? zzjb.UNINITIALIZED : q1.b(str.charAt(0)), 1);
    }

    public void b() {
        i3 i3Var = (i3) this.b;
        i3Var.v();
        q0 q0VarT = i3Var.t();
        f1 f1Var = (f1) i3Var.b;
        f1Var.n.getClass();
        if (q0VarT.B(System.currentTimeMillis())) {
            i3Var.t().n.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                i3Var.zzj().o.b("Detected application was in foreground");
                f1Var.n.getClass();
                g(System.currentTimeMillis());
            }
        }
    }

    public void c(long j2) {
        i3 i3Var = (i3) this.b;
        i3Var.v();
        i3Var.C();
        if (i3Var.t().B(j2)) {
            i3Var.t().n.a(true);
            ((f1) i3Var.b).j().E();
        }
        i3Var.t().r.g(j2);
        if (i3Var.t().n.b()) {
            g(j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public void d(zzjc$zza zzjc_zza, int i2) {
        zzal zzalVar = zzal.UNSET;
        if (i2 == -30) {
            zzalVar = zzal.TCF;
        } else if (i2 == -20) {
            zzalVar = zzal.API;
        } else if (i2 == -10) {
            zzalVar = zzal.MANIFEST;
        } else if (i2 == 0) {
            zzalVar = zzal.API;
        } else if (i2 == 30) {
            zzalVar = zzal.INITIALIZATION;
        }
        ((EnumMap) this.b).put(zzjc_zza, zzalVar);
    }

    public void e(zzjc$zza zzjc_zza, zzal zzalVar) {
        ((EnumMap) this.b).put(zzjc_zza, zzalVar);
    }

    public void g(long j2) {
        i3 i3Var = (i3) this.b;
        i3Var.v();
        f1 f1Var = (f1) i3Var.b;
        if (f1Var.e()) {
            i3Var.t().r.g(j2);
            f1Var.n.getClass();
            i3Var.zzj().o.c("Session started, time", Long.valueOf(SystemClock.elapsedRealtime()));
            long j3 = j2 / 1000;
            i3Var.w().C(j2, Long.valueOf(j3), ComposeSessionReplayConstants.CSS.AUTO, "_sid");
            i3Var.t().s.g(j3);
            i3Var.t().n.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j3);
            i3Var.w().N(ComposeSessionReplayConstants.CSS.AUTO, "_s", bundle, j2);
            String strU = i3Var.t().x.u();
            if (TextUtils.isEmpty(strU)) {
                return;
            }
            i3Var.w().N(ComposeSessionReplayConstants.CSS.AUTO, "_ssr", com.airbnb.lottie.compose.a.b("_ffr", strU), j2);
        }
    }

    public h0 h() {
        h0 h0Var = f1.a((Service) this.b, null, null).f21418i;
        f1.d(h0Var);
        return h0Var;
    }

    public String toString() {
        switch (this.f21427a) {
            case 0:
                StringBuilder sb = new StringBuilder("1");
                for (zzjc$zza zzjc_zza : zzjc$zza.values()) {
                    zzal zzalVar = (zzal) ((EnumMap) this.b).get(zzjc_zza);
                    if (zzalVar == null) {
                        zzalVar = zzal.UNSET;
                    }
                    sb.append(zzalVar.zzl);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void zza(zzs zzsVar, String str, List list, boolean z, boolean z2) {
        j0 j0Var;
        v0 v0Var = (v0) this.b;
        int i2 = y0.f21722a[zzsVar.ordinal()];
        if (i2 == 1) {
            j0Var = v0Var.zzj().n;
        } else if (i2 != 2) {
            if (i2 != 3) {
                j0Var = i2 != 4 ? v0Var.zzj().f21449m : v0Var.zzj().o;
            } else if (z) {
                j0Var = v0Var.zzj().f21447k;
            } else {
                j0Var = !z2 ? v0Var.zzj().f21448l : v0Var.zzj().f21446j;
            }
        } else if (z) {
            j0Var = v0Var.zzj().f21444h;
        } else {
            j0Var = !z2 ? v0Var.zzj().f21445i : v0Var.zzj().f21443g;
        }
        int size = list.size();
        if (size == 1) {
            j0Var.c(str, list.get(0));
            return;
        }
        if (size == 2) {
            j0Var.a(list.get(0), str, list.get(1));
        } else if (size != 3) {
            j0Var.b(str);
        } else {
            j0Var.d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    public /* synthetic */ g(Object obj, int i2) {
        this.f21427a = i2;
        this.b = obj;
    }

    public g() {
        this.f21427a = 0;
        this.b = new EnumMap(zzjc$zza.class);
    }

    public g(EnumMap enumMap) {
        this.f21427a = 0;
        EnumMap enumMap2 = new EnumMap(zzjc$zza.class);
        this.b = enumMap2;
        enumMap2.putAll(enumMap);
    }

    @Override // com.google.android.gms.measurement.internal.z3
    public void zza(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        x1 x1Var = (x1) this.b;
        f1 f1Var = (f1) x1Var.b;
        if (zIsEmpty) {
            f1Var.n.getClass();
            x1Var.O(ComposeSessionReplayConstants.CSS.AUTO, "_err", bundle, true, true, System.currentTimeMillis());
        } else {
            f1Var.getClass();
            defpackage.e.f("Unexpected call on client side");
        }
    }
}
