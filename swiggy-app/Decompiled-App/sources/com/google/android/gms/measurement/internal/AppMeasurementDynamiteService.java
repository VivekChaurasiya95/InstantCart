package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.zzdj;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.internal.measurement.zzdr;
import com.google.android.gms.internal.measurement.zzdt;
import com.google.android.gms.internal.measurement.zzrw;
import in.juspay.airborne.ota.Constants;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends zzdj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f1 f21316a = null;
    public final androidx.collection.g b = new androidx.collection.g(0);

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void beginAdUnitExposure(@NonNull String str, long j2) throws RemoteException {
        zza();
        this.f21316a.h().B(j2, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.M(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void clearMeasurementEnabled(long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.z();
        Object obj = null;
        x1Var.zzl().E(new androidx.camera.core.impl.utils.futures.j(x1Var, obj, false, 13));
    }

    public final void d(String str, zzdl zzdlVar) {
        zza();
        a4 a4Var = this.f21316a.f21421l;
        f1.b(a4Var);
        a4Var.Y(str, zzdlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void endAdUnitExposure(@NonNull String str, long j2) throws RemoteException {
        zza();
        this.f21316a.h().E(j2, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void generateEventId(zzdl zzdlVar) throws RemoteException {
        zza();
        a4 a4Var = this.f21316a.f21421l;
        f1.b(a4Var);
        long jG0 = a4Var.G0();
        zza();
        a4 a4Var2 = this.f21316a.f21421l;
        f1.b(a4Var2);
        a4Var2.R(zzdlVar, jG0);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getAppInstanceId(zzdl zzdlVar) throws RemoteException {
        zza();
        a1 a1Var = this.f21316a.f21419j;
        f1.d(a1Var);
        a1Var.E(new androidx.camera.core.impl.utils.futures.j(this, zzdlVar, false, 12));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getCachedAppInstanceId(zzdl zzdlVar) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        d((String) x1Var.f21711h.get(), zzdlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getConditionalUserProperties(String str, String str2, zzdl zzdlVar) throws RemoteException {
        zza();
        a1 a1Var = this.f21316a.f21419j;
        f1.d(a1Var);
        a1Var.E(new androidx.appcompat.view.menu.f(this, zzdlVar, str, str2, 8));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getCurrentScreenClass(zzdl zzdlVar) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        q2 q2Var = ((f1) x1Var.b).o;
        f1.c(q2Var);
        r2 r2Var = q2Var.f21576d;
        d(r2Var != null ? r2Var.b : null, zzdlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getCurrentScreenName(zzdl zzdlVar) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        q2 q2Var = ((f1) x1Var.b).o;
        f1.c(q2Var);
        r2 r2Var = q2Var.f21576d;
        d(r2Var != null ? r2Var.f21603a : null, zzdlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getGmpAppId(zzdl zzdlVar) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        f1 f1Var = (f1) x1Var.b;
        String string = f1Var.b;
        if (string == null) {
            string = null;
            try {
                Context context = f1Var.f21411a;
                String strA = f1Var.s;
                com.google.android.gms.common.internal.c0.i(context);
                Resources resources = context.getResources();
                if (TextUtils.isEmpty(strA)) {
                    strA = u1.a(context);
                }
                int identifier = resources.getIdentifier("google_app_id", "string", strA);
                if (identifier != 0) {
                    try {
                        string = resources.getString(identifier);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            } catch (IllegalStateException e2) {
                h0 h0Var = f1Var.f21418i;
                f1.d(h0Var);
                h0Var.f21443g.c("getGoogleAppId failed with exception", e2);
            }
        }
        d(string, zzdlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getMaxUserProperties(String str, zzdl zzdlVar) throws RemoteException {
        zza();
        f1.c(this.f21316a.p);
        com.google.android.gms.common.internal.c0.f(str);
        zza();
        a4 a4Var = this.f21316a.f21421l;
        f1.b(a4Var);
        a4Var.Q(zzdlVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getSessionId(zzdl zzdlVar) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.zzl().E(new com.google.common.util.concurrent.h(x1Var, zzdlVar, false, 16));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getTestFlag(zzdl zzdlVar, int i2) throws RemoteException {
        zza();
        int i3 = 2;
        if (i2 == 0) {
            a4 a4Var = this.f21316a.f21421l;
            f1.b(a4Var);
            x1 x1Var = this.f21316a.p;
            f1.c(x1Var);
            AtomicReference atomicReference = new AtomicReference();
            a4Var.Y((String) x1Var.zzl().A(atomicReference, 15000L, "String test flag value", new z1(x1Var, atomicReference, i3)), zzdlVar);
            return;
        }
        int i4 = 1;
        if (i2 == 1) {
            a4 a4Var2 = this.f21316a.f21421l;
            f1.b(a4Var2);
            x1 x1Var2 = this.f21316a.p;
            f1.c(x1Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            a4Var2.R(zzdlVar, ((Long) x1Var2.zzl().A(atomicReference2, 15000L, "long test flag value", new i2(x1Var2, atomicReference2, 0))).longValue());
            return;
        }
        if (i2 == 2) {
            a4 a4Var3 = this.f21316a.f21421l;
            f1.b(a4Var3);
            x1 x1Var3 = this.f21316a.p;
            f1.c(x1Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            double dDoubleValue = ((Double) x1Var3.zzl().A(atomicReference3, 15000L, "double test flag value", new i2(x1Var3, atomicReference3, i4))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                zzdlVar.zza(bundle);
                return;
            } catch (RemoteException e2) {
                h0 h0Var = ((f1) a4Var3.b).f21418i;
                f1.d(h0Var);
                h0Var.f21446j.c("Error returning double value to wrapper", e2);
                return;
            }
        }
        int i5 = 3;
        if (i2 == 3) {
            a4 a4Var4 = this.f21316a.f21421l;
            f1.b(a4Var4);
            x1 x1Var4 = this.f21316a.p;
            f1.c(x1Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            a4Var4.Q(zzdlVar, ((Integer) x1Var4.zzl().A(atomicReference4, 15000L, "int test flag value", new z1(x1Var4, atomicReference4, i5))).intValue());
            return;
        }
        if (i2 != 4) {
            return;
        }
        a4 a4Var5 = this.f21316a.f21421l;
        f1.b(a4Var5);
        x1 x1Var5 = this.f21316a.p;
        f1.c(x1Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        a4Var5.U(zzdlVar, ((Boolean) x1Var5.zzl().A(atomicReference5, 15000L, "boolean test flag value", new z1(x1Var5, atomicReference5, i4))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void getUserProperties(String str, String str2, boolean z, zzdl zzdlVar) throws RemoteException {
        zza();
        a1 a1Var = this.f21316a.f21419j;
        f1.d(a1Var);
        a1Var.E(new h2(this, zzdlVar, str, str2, z, 2));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void initForTests(@NonNull Map map) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void initialize(com.google.android.gms.dynamic.a aVar, zzdt zzdtVar, long j2) throws RemoteException {
        f1 f1Var = this.f21316a;
        if (f1Var == null) {
            Context context = (Context) com.google.android.gms.dynamic.b.k(aVar);
            com.google.android.gms.common.internal.c0.i(context);
            this.f21316a = f1.a(context, zzdtVar, Long.valueOf(j2));
        } else {
            h0 h0Var = f1Var.f21418i;
            f1.d(h0Var);
            h0Var.f21446j.b("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void isDataCollectionEnabled(zzdl zzdlVar) throws RemoteException {
        zza();
        a1 a1Var = this.f21316a.f21419j;
        f1.d(a1Var);
        a1Var.E(new com.google.common.util.concurrent.h(this, zzdlVar, false, 17));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z, boolean z2, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.O(str, str2, bundle, z, z2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzdl zzdlVar, long j2) throws RemoteException {
        zza();
        com.google.android.gms.common.internal.c0.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", Constants.APP_DIR);
        zzbh zzbhVar = new zzbh(str2, new zzbc(bundle), Constants.APP_DIR, j2);
        a1 a1Var = this.f21316a.f21419j;
        f1.d(a1Var);
        a1Var.E(new androidx.appcompat.view.menu.f(this, zzdlVar, zzbhVar, str, 4));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void logHealthData(int i2, @NonNull String str, @NonNull com.google.android.gms.dynamic.a aVar, @NonNull com.google.android.gms.dynamic.a aVar2, @NonNull com.google.android.gms.dynamic.a aVar3) throws RemoteException {
        zza();
        Object objK = aVar == null ? null : com.google.android.gms.dynamic.b.k(aVar);
        Object objK2 = aVar2 == null ? null : com.google.android.gms.dynamic.b.k(aVar2);
        Object objK3 = aVar3 != null ? com.google.android.gms.dynamic.b.k(aVar3) : null;
        h0 h0Var = this.f21316a.f21418i;
        f1.d(h0Var);
        h0Var.C(i2, true, false, str, objK, objK2, objK3);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void onActivityCreated(@NonNull com.google.android.gms.dynamic.a aVar, @NonNull Bundle bundle, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        k2 k2Var = x1Var.f21707d;
        if (k2Var != null) {
            x1 x1Var2 = this.f21316a.p;
            f1.c(x1Var2);
            x1Var2.U();
            k2Var.onActivityCreated((Activity) com.google.android.gms.dynamic.b.k(aVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void onActivityDestroyed(@NonNull com.google.android.gms.dynamic.a aVar, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        k2 k2Var = x1Var.f21707d;
        if (k2Var != null) {
            x1 x1Var2 = this.f21316a.p;
            f1.c(x1Var2);
            x1Var2.U();
            k2Var.onActivityDestroyed((Activity) com.google.android.gms.dynamic.b.k(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void onActivityPaused(@NonNull com.google.android.gms.dynamic.a aVar, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        k2 k2Var = x1Var.f21707d;
        if (k2Var != null) {
            x1 x1Var2 = this.f21316a.p;
            f1.c(x1Var2);
            x1Var2.U();
            k2Var.onActivityPaused((Activity) com.google.android.gms.dynamic.b.k(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void onActivityResumed(@NonNull com.google.android.gms.dynamic.a aVar, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        k2 k2Var = x1Var.f21707d;
        if (k2Var != null) {
            x1 x1Var2 = this.f21316a.p;
            f1.c(x1Var2);
            x1Var2.U();
            k2Var.onActivityResumed((Activity) com.google.android.gms.dynamic.b.k(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void onActivitySaveInstanceState(com.google.android.gms.dynamic.a aVar, zzdl zzdlVar, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        k2 k2Var = x1Var.f21707d;
        Bundle bundle = new Bundle();
        if (k2Var != null) {
            x1 x1Var2 = this.f21316a.p;
            f1.c(x1Var2);
            x1Var2.U();
            k2Var.onActivitySaveInstanceState((Activity) com.google.android.gms.dynamic.b.k(aVar), bundle);
        }
        try {
            zzdlVar.zza(bundle);
        } catch (RemoteException e2) {
            h0 h0Var = this.f21316a.f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Error returning bundle value to wrapper", e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void onActivityStarted(@NonNull com.google.android.gms.dynamic.a aVar, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        if (x1Var.f21707d != null) {
            x1 x1Var2 = this.f21316a.p;
            f1.c(x1Var2);
            x1Var2.U();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void onActivityStopped(@NonNull com.google.android.gms.dynamic.a aVar, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        if (x1Var.f21707d != null) {
            x1 x1Var2 = this.f21316a.p;
            f1.c(x1Var2);
            x1Var2.U();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void performAction(Bundle bundle, zzdl zzdlVar, long j2) throws RemoteException {
        zza();
        zzdlVar.zza(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void registerOnMeasurementEventListener(zzdq zzdqVar) throws RemoteException {
        Object aVar;
        zza();
        synchronized (this.b) {
            try {
                aVar = (w1) this.b.get(Integer.valueOf(zzdqVar.zza()));
                if (aVar == null) {
                    aVar = new a(this, zzdqVar);
                    this.b.put(Integer.valueOf(zzdqVar.zza()), aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.z();
        if (x1Var.f21709f.add(aVar)) {
            return;
        }
        x1Var.zzj().f21446j.b("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void resetAnalyticsData(long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.a0(null);
        x1Var.zzl().E(new f2(x1Var, j2, 1));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j2) throws RemoteException {
        zza();
        f1 f1Var = this.f21316a;
        if (bundle == null) {
            h0 h0Var = f1Var.f21418i;
            f1.d(h0Var);
            h0Var.f21443g.b("Conditional user property must not be null");
        } else {
            x1 x1Var = f1Var.p;
            f1.c(x1Var);
            x1Var.Z(bundle, j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setConsent(@NonNull Bundle bundle, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        a1 a1VarZzl = x1Var.zzl();
        com.android.volley.f fVar = new com.android.volley.f();
        fVar.f14901c = x1Var;
        fVar.f14902d = bundle;
        fVar.b = j2;
        a1VarZzl.F(fVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setConsentThirdParty(@NonNull Bundle bundle, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.E(bundle, -20, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setCurrentScreen(@NonNull com.google.android.gms.dynamic.a aVar, @NonNull String str, @NonNull String str2, long j2) throws RemoteException {
        zza();
        q2 q2Var = this.f21316a.o;
        f1.c(q2Var);
        Activity activity = (Activity) com.google.android.gms.dynamic.b.k(aVar);
        if (!((f1) q2Var.b).f21416g.L()) {
            q2Var.zzj().f21448l.b("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        r2 r2Var = q2Var.f21576d;
        if (r2Var == null) {
            q2Var.zzj().f21448l.b("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (q2Var.f21579g.get(activity) == null) {
            q2Var.zzj().f21448l.b("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = q2Var.D(activity.getClass());
        }
        boolean zEquals = Objects.equals(r2Var.b, str2);
        boolean zEquals2 = Objects.equals(r2Var.f21603a, str);
        if (zEquals && zEquals2) {
            q2Var.zzj().f21448l.b("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > ((f1) q2Var.b).f21416g.x(null, false))) {
            q2Var.zzj().f21448l.c("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2.length() <= 0 || str2.length() > ((f1) q2Var.b).f21416g.x(null, false)) {
            q2Var.zzj().f21448l.c("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        q2Var.zzj().o.a(str == null ? "null" : str, "Setting current screen to name, class", str2);
        r2 r2Var2 = new r2(str, str2, q2Var.u().G0());
        q2Var.f21579g.put(activity, r2Var2);
        q2Var.F(activity, r2Var2, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.z();
        x1Var.zzl().E(new com.google.android.exoplayer2.ui.b(x1Var, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        a1 a1VarZzl = x1Var.zzl();
        a2 a2Var = new a2();
        a2Var.f21333c = x1Var;
        a2Var.b = bundle2;
        a1VarZzl.E(a2Var);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setDefaultEventParametersWithBackfill(@NonNull Bundle bundle) {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        if (((f1) x1Var.b).f21416g.I(null, t.k1)) {
            Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
            a1 a1VarZzl = x1Var.zzl();
            b2 b2Var = new b2();
            b2Var.f21350c = x1Var;
            b2Var.b = bundle2;
            a1VarZzl.E(b2Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setEventInterceptor(zzdq zzdqVar) throws RemoteException {
        zza();
        in.swiggy.android.mndutils.n nVar = new in.swiggy.android.mndutils.n(9, this, zzdqVar);
        a1 a1Var = this.f21316a.f21419j;
        f1.d(a1Var);
        boolean zG = a1Var.G();
        f1 f1Var = this.f21316a;
        boolean z = false;
        if (!zG) {
            a1 a1Var2 = f1Var.f21419j;
            f1.d(a1Var2);
            a1Var2.E(new com.google.common.util.concurrent.h(this, nVar, z, 15));
            return;
        }
        x1 x1Var = f1Var.p;
        f1.c(x1Var);
        x1Var.v();
        x1Var.z();
        t1 t1Var = x1Var.f21708e;
        if (nVar != t1Var) {
            com.google.android.gms.common.internal.c0.l(t1Var == null, "EventInterceptor already set.");
        }
        x1Var.f21708e = nVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setInstanceIdProvider(zzdr zzdrVar) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setMeasurementEnabled(boolean z, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        Boolean boolValueOf = Boolean.valueOf(z);
        x1Var.z();
        x1Var.zzl().E(new androidx.camera.core.impl.utils.futures.j(x1Var, boolValueOf, false, 13));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setMinimumSessionDuration(long j2) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setSessionTimeoutDuration(long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.zzl().E(new f2(x1Var, j2, 0));
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setSgtmDebugInfo(@NonNull Intent intent) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        f1 f1Var = (f1) x1Var.b;
        if (zzrw.zza()) {
            f fVar = f1Var.f21416g;
            f fVar2 = f1Var.f21416g;
            if (fVar.I(null, t.w0)) {
                Uri data = intent.getData();
                if (data == null) {
                    x1Var.zzj().f21449m.b("Activity intent has no data. Preview Mode was not enabled.");
                    return;
                }
                String queryParameter = data.getQueryParameter("sgtm_debug_enable");
                if (queryParameter == null || !queryParameter.equals("1")) {
                    x1Var.zzj().f21449m.b("Preview Mode was not enabled.");
                    fVar2.f21406d = null;
                    return;
                }
                String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
                if (TextUtils.isEmpty(queryParameter2)) {
                    return;
                }
                x1Var.zzj().f21449m.c("Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
                fVar2.f21406d = queryParameter2;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setUserId(@NonNull String str, long j2) throws RemoteException {
        zza();
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        if (str != null && TextUtils.isEmpty(str)) {
            h0 h0Var = ((f1) x1Var.b).f21418i;
            f1.d(h0Var);
            h0Var.f21446j.b("User ID must be non-empty or null");
        } else {
            a1 a1VarZzl = x1Var.zzl();
            com.google.common.util.concurrent.h hVar = new com.google.common.util.concurrent.h(14);
            hVar.b = x1Var;
            hVar.f23144c = str;
            a1VarZzl.E(hVar);
            x1Var.Q(null, "_id", str, true, j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull com.google.android.gms.dynamic.a aVar, boolean z, long j2) throws RemoteException {
        zza();
        Object objK = com.google.android.gms.dynamic.b.k(aVar);
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.Q(str, str2, objK, z, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    public void unregisterOnMeasurementEventListener(zzdq zzdqVar) throws RemoteException {
        Object aVar;
        zza();
        synchronized (this.b) {
            aVar = (w1) this.b.remove(Integer.valueOf(zzdqVar.zza()));
        }
        if (aVar == null) {
            aVar = new a(this, zzdqVar);
        }
        x1 x1Var = this.f21316a.p;
        f1.c(x1Var);
        x1Var.z();
        if (x1Var.f21709f.remove(aVar)) {
            return;
        }
        x1Var.zzj().f21446j.b("OnEventListener had not been registered");
    }

    public final void zza() {
        if (this.f21316a != null) {
            return;
        }
        defpackage.e.f("Attempting to perform action before initialize.");
    }
}
