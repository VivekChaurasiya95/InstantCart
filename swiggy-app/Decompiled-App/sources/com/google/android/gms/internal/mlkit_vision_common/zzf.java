package com.google.android.gms.internal.mlkit_vision_common;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzf {
    public static int zza(int i2, int i3, String str) {
        String strZza;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZza = zzg.zza("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                c.t(l.i(i3, "negative size: "));
                return 0;
            }
            strZza = zzg.zza("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        a.i(zzd(i2, i3, FirebaseAnalytics.Param.INDEX));
        return 0;
    }

    public static void zzc(int i2, int i3, int i4) {
        String strZzd;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzd = zzd(i2, i4, "start index");
            } else {
                strZzd = (i3 < 0 || i3 > i4) ? zzd(i3, i4, "end index") : zzg.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzd);
        }
    }

    private static String zzd(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzg.zza("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzg.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        c.t(l.i(i3, "negative size: "));
        return null;
    }
}
