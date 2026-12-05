package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import defpackage.e;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzaz {
    public static int zza(int i2, int i3, String str) {
        String strZzb;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZzb = zzba.zzb("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                c.t(l.i(i3, "negative size: "));
                return 0;
            }
            strZzb = zzba.zzb("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZzb);
    }

    public static int zzb(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        a.i(zzg(i2, i3, FirebaseAnalytics.Param.INDEX));
        return 0;
    }

    public static Object zzc(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        c.s("Executor was null.");
        return null;
    }

    public static void zzd(boolean z) {
        if (z) {
            return;
        }
        a.w();
    }

    public static void zze(int i2, int i3, int i4) {
        String strZzg;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzg = zzg(i2, i4, "start index");
            } else {
                strZzg = (i3 < 0 || i3 > i4) ? zzg(i3, i4, "end index") : zzba.zzb("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzg);
        }
    }

    public static void zzf(boolean z, Object obj) {
        if (z) {
            return;
        }
        e.f((String) obj);
    }

    private static String zzg(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzba.zzb("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzba.zzb("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        c.t(l.i(i3, "negative size: "));
        return null;
    }
}
