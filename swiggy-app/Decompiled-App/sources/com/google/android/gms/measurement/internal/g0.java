package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.payu.threedsbase.constants.APIConstants;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 {
    public static final AtomicReference b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference f21428c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference f21429d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f21430a;

    public g0(u0 u0Var) {
        this.f21430a = u0Var;
    }

    public static String d(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        com.google.android.gms.common.internal.c0.i(atomicReference);
        com.google.android.gms.common.internal.c0.a(strArr.length == strArr2.length);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (Objects.equals(str, strArr[i2])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        if (strArr3[i2] == null) {
                            strArr3[i2] = strArr2[i2] + "(" + strArr[i2] + ")";
                        }
                        str2 = strArr3[i2];
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(Bundle bundle) {
        String strE;
        if (bundle == null) {
            return null;
        }
        if (!this.f21430a.b()) {
            return bundle.toString();
        }
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbY.length() != 8) {
                sbY.append(", ");
            }
            sbY.append(f(str));
            sbY.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strE = e(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strE = e((Object[]) obj);
            } else {
                strE = obj instanceof ArrayList ? e(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbY.append(strE);
        }
        sbY.append("}]");
        return sbY.toString();
    }

    public final String b(zzbh zzbhVar) {
        String string;
        u0 u0Var = this.f21430a;
        if (!u0Var.b()) {
            return zzbhVar.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(zzbhVar.f21748c);
        sb.append(",name=");
        sb.append(c(zzbhVar.f21747a));
        sb.append(",params=");
        zzbc zzbcVar = zzbhVar.b;
        if (zzbcVar == null) {
            string = null;
        } else {
            string = !u0Var.b() ? zzbcVar.f21746a.toString() : a(zzbcVar.x1());
        }
        sb.append(string);
        return sb.toString();
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f21430a.b()) {
            return str;
        }
        return d(str, s1.f21615c, s1.f21614a, b);
    }

    public final String e(Object[] objArr) {
        if (objArr == null) {
            return APIConstants.AUTHENTICATION_INFO_VALUE;
        }
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("[");
        for (Object obj : objArr) {
            String strA = obj instanceof Bundle ? a((Bundle) obj) : String.valueOf(obj);
            if (strA != null) {
                if (sbY.length() != 1) {
                    sbY.append(", ");
                }
                sbY.append(strA);
            }
        }
        sbY.append("]");
        return sbY.toString();
    }

    public final String f(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f21430a.b()) {
            return str;
        }
        return d(str, r1.b, r1.f21599a, f21428c);
    }

    public final String g(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f21430a.b()) {
            return str;
        }
        if (str.startsWith("_exp_")) {
            return defpackage.w.D("experiment_id(", str, ")");
        }
        return d(str, u1.b, u1.f21651a, f21429d);
    }
}
