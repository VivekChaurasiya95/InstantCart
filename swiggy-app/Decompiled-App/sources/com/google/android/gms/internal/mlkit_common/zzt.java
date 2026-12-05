package com.google.android.gms.internal.mlkit_common;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import defpackage.e;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzt {
    public static int zza(int i2, int i3, String str) {
        String strZza;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZza = zzu.zza("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                c.t(l.i(i3, "negative size: "));
                return 0;
            }
            strZza = zzu.zza("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        a.i(zzf(i2, i3, FirebaseAnalytics.Param.INDEX));
        return 0;
    }

    public static Object zzc(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        c.s((String) obj2);
        return null;
    }

    public static void zzd(int i2, int i3, int i4) {
        String strZzf;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzf = zzf(i2, i4, "start index");
            } else {
                strZzf = (i3 < 0 || i3 > i4) ? zzf(i3, i4, "end index") : zzu.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzf);
        }
    }

    public static void zze(boolean z, Object obj) {
        if (z) {
            return;
        }
        e.f("A SourcePolicy can only set internal() or external() once.");
    }

    private static String zzf(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzu.zza("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzu.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        c.t(l.i(i3, "negative size: "));
        return null;
    }
}
