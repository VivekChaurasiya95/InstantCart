package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import defpackage.e;

/* JADX INFO: loaded from: classes.dex */
public final class zziw {
    public static int zza(int i2, int i3, String str) {
        String strZzb;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZzb = zzix.zzb("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                c.t(l.i(i3, "negative size: "));
                return 0;
            }
            strZzb = zzix.zzb("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZzb);
    }

    public static int zzb(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        kotlinx.io.a.i(zzi(i2, i3, FirebaseAnalytics.Param.INDEX));
        return 0;
    }

    public static Object zzc(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        c.s((String) obj2);
        return null;
    }

    public static Object zzd(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        c.s(zzix.zzb("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", obj2));
        return null;
    }

    public static void zze(boolean z, Object obj) {
        if (z) {
            return;
        }
        c.t((String) obj);
    }

    public static void zzf(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        c.t(zzix.zzb(str, obj, obj2));
    }

    public static void zzg(int i2, int i3, int i4) {
        String strZzi;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzi = zzi(i2, i4, "start index");
            } else {
                strZzi = (i3 < 0 || i3 > i4) ? zzi(i3, i4, "end index") : zzix.zzb("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzi);
        }
    }

    public static void zzh(boolean z, Object obj) {
        if (z) {
            return;
        }
        e.f((String) obj);
    }

    private static String zzi(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzix.zzb("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzix.zzb("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        c.t(l.i(i3, "negative size: "));
        return null;
    }
}
