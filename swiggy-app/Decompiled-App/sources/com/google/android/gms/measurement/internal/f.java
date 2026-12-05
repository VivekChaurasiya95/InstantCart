package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzqy;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends androidx.compose.animation.core.v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f21405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f21407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f21408f;

    public static long K() {
        return ((Long) t.E.a(null)).longValue();
    }

    public final boolean A() {
        if (this.f21405c == null) {
            Boolean boolG = G("app_measurement_lite");
            this.f21405c = boolG;
            if (boolG == null) {
                this.f21405c = Boolean.FALSE;
            }
        }
        return this.f21405c.booleanValue() || !((f1) this.b).f21414e;
    }

    public final Bundle B() {
        f1 f1Var = (f1) this.b;
        try {
            if (f1Var.f21411a.getPackageManager() == null) {
                zzj().f21443g.b("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoB = com.google.android.gms.common.wrappers.c.a(f1Var.f21411a).b(128, f1Var.f21411a.getPackageName());
            if (applicationInfoB != null) {
                return applicationInfoB.metaData;
            }
            zzj().f21443g.b("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            zzj().f21443g.c("Failed to load metadata: Package name not found", e2);
            return null;
        }
    }

    public final int C(String str, a0 a0Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) a0Var.a(null)).intValue();
        }
        String strA = this.f21407e.a(str, a0Var.f21319a);
        if (TextUtils.isEmpty(strA)) {
            return ((Integer) a0Var.a(null)).intValue();
        }
        try {
            return ((Integer) a0Var.a(Integer.valueOf(Integer.parseInt(strA)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) a0Var.a(null)).intValue();
        }
    }

    public final long D(String str, a0 a0Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) a0Var.a(null)).longValue();
        }
        String strA = this.f21407e.a(str, a0Var.f21319a);
        if (TextUtils.isEmpty(strA)) {
            return ((Long) a0Var.a(null)).longValue();
        }
        try {
            return ((Long) a0Var.a(Long.valueOf(Long.parseLong(strA)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) a0Var.a(null)).longValue();
        }
    }

    public final zzjb E(String str, boolean z) {
        Object obj;
        com.google.android.gms.common.internal.c0.f(str);
        Bundle bundleB = B();
        if (bundleB == null) {
            zzj().f21443g.b("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleB.get(str);
        }
        if (obj == null) {
            return zzjb.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return zzjb.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return zzjb.DENIED;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return zzjb.POLICY;
        }
        zzj().f21446j.c("Invalid manifest metadata for", str);
        return zzjb.UNINITIALIZED;
    }

    public final String F(String str, a0 a0Var) {
        return TextUtils.isEmpty(str) ? (String) a0Var.a(null) : (String) a0Var.a(this.f21407e.a(str, a0Var.f21319a));
    }

    public final Boolean G(String str) {
        com.google.android.gms.common.internal.c0.f(str);
        Bundle bundleB = B();
        if (bundleB == null) {
            zzj().f21443g.b("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleB.containsKey(str)) {
            return Boolean.valueOf(bundleB.getBoolean(str));
        }
        return null;
    }

    public final boolean H(String str, a0 a0Var) {
        return I(str, a0Var);
    }

    public final boolean I(String str, a0 a0Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) a0Var.a(null)).booleanValue();
        }
        String strA = this.f21407e.a(str, a0Var.f21319a);
        return TextUtils.isEmpty(strA) ? ((Boolean) a0Var.a(null)).booleanValue() : ((Boolean) a0Var.a(Boolean.valueOf("1".equals(strA)))).booleanValue();
    }

    public final boolean J(String str) {
        return "1".equals(this.f21407e.a(str, "measurement.event_sampling_enabled"));
    }

    public final boolean L() {
        Boolean boolG = G("google_analytics_automatic_screen_reporting_enabled");
        return boolG == null || boolG.booleanValue();
    }

    public final double w(String str, a0 a0Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) a0Var.a(null)).doubleValue();
        }
        String strA = this.f21407e.a(str, a0Var.f21319a);
        if (TextUtils.isEmpty(strA)) {
            return ((Double) a0Var.a(null)).doubleValue();
        }
        try {
            return ((Double) a0Var.a(Double.valueOf(Double.parseDouble(strA)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) a0Var.a(null)).doubleValue();
        }
    }

    public final int x(String str, boolean z) {
        if (!zzqy.zza() || !((f1) this.b).f21416g.I(null, t.T0)) {
            return 100;
        }
        if (z) {
            return Math.max(Math.min(C(str, t.T), 500), 100);
        }
        return 500;
    }

    public final String y(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            com.google.android.gms.common.internal.c0.i(str2);
            return str2;
        } catch (ClassNotFoundException e2) {
            zzj().f21443g.c("Could not find SystemProperties class", e2);
            return "";
        } catch (IllegalAccessException e3) {
            zzj().f21443g.c("Could not access SystemProperties.get()", e3);
            return "";
        } catch (NoSuchMethodException e4) {
            zzj().f21443g.c("Could not find SystemProperties.get() method", e4);
            return "";
        } catch (InvocationTargetException e5) {
            zzj().f21443g.c("SystemProperties.get() threw an exception", e5);
            return "";
        }
    }

    public final boolean z(a0 a0Var) {
        return I(null, a0Var);
    }
}
