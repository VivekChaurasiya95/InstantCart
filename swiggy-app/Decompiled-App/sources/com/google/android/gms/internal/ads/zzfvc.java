package com.google.android.gms.internal.ads;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfvc {
    public static int zza(int i2, int i3, String str) {
        String strZzb;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZzb = zzfvt.zzb("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                c.t(l.i(i3, "negative size: "));
                return 0;
            }
            strZzb = zzfvt.zzb("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZzb);
    }

    public static int zzb(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        kotlinx.io.a.i(zzn(i2, i3, FirebaseAnalytics.Param.INDEX));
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
        c.s(zzfvt.zzb(str, obj2));
        return null;
    }

    public static void zze(boolean z) {
        if (z) {
            return;
        }
        kotlinx.io.a.w();
    }

    public static void zzf(boolean z, Object obj) {
        if (z) {
            return;
        }
        c.t((String) obj);
    }

    public static void zzg(boolean z, String str, char c2) {
        if (z) {
            return;
        }
        c.t(zzfvt.zzb(str, Character.valueOf(c2)));
    }

    public static void zzh(boolean z, String str, long j2) {
        if (z) {
            return;
        }
        c.t(zzfvt.zzb(str, Long.valueOf(j2)));
    }

    public static void zzi(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        c.t(zzfvt.zzb(str, obj));
    }

    public static void zzj(boolean z, String str, int i2, int i3) {
        if (z) {
            return;
        }
        c.t(zzfvt.zzb(str, Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public static void zzk(int i2, int i3, int i4) {
        String strZzn;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzn = zzn(i2, i4, "start index");
            } else {
                strZzn = (i3 < 0 || i3 > i4) ? zzn(i3, i4, "end index") : zzfvt.zzb("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzn);
        }
    }

    public static void zzl(boolean z) {
        if (z) {
            return;
        }
        kotlinx.io.a.z();
    }

    public static void zzm(boolean z, Object obj) {
        if (z) {
            return;
        }
        e.f((String) obj);
    }

    private static String zzn(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzfvt.zzb("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzfvt.zzb("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        c.t(l.i(i3, "negative size: "));
        return null;
    }
}
