package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.internal.c;
import defpackage.e;
import defpackage.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzg {
    public static boolean zza(zzaq zzaqVar, zzaq zzaqVar2) {
        if (!zzaqVar.getClass().equals(zzaqVar2.getClass())) {
            return false;
        }
        if ((zzaqVar instanceof zzax) || (zzaqVar instanceof zzao)) {
            return true;
        }
        if (zzaqVar instanceof zzai) {
            if (Double.isNaN(zzaqVar.zze().doubleValue()) || Double.isNaN(zzaqVar2.zze().doubleValue())) {
                return false;
            }
            return zzaqVar.zze().equals(zzaqVar2.zze());
        }
        if (zzaqVar instanceof zzas) {
            return zzaqVar.zzf().equals(zzaqVar2.zzf());
        }
        if (zzaqVar instanceof zzag) {
            return zzaqVar.zzd().equals(zzaqVar2.zzd());
        }
        return zzaqVar == zzaqVar2;
    }

    public static boolean zzb(zzaq zzaqVar) {
        if (zzaqVar == null) {
            return false;
        }
        Double dZze = zzaqVar.zze();
        return !dZze.isNaN() && dZze.doubleValue() >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && dZze.equals(Double.valueOf(Math.floor(dZze.doubleValue())));
    }

    public static void zzc(String str, int i2, List<zzaq> list) {
        if (list.size() <= i2) {
            return;
        }
        d.e(str, i2, " operation requires at most ", " parameters found ", list.size());
    }

    public static long zzc(double d2) {
        return ((long) zzb(d2)) & 4294967295L;
    }

    public static void zzb(zzbv zzbvVar, int i2, List<zzaq> list) {
        zzb(zzbvVar.name(), i2, list);
    }

    public static void zzb(String str, int i2, List<zzaq> list) {
        if (list.size() >= i2) {
            return;
        }
        d.e(str, i2, " operation requires at least ", " parameters found ", list.size());
    }

    public static int zzb(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2) || d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return 0;
        }
        return (int) ((Math.floor(Math.abs(d2)) * ((double) (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : -1))) % 4.294967296E9d);
    }

    public static int zza(zzh zzhVar) {
        int iZzb = zzb(zzhVar.zza("runtime.counter").zze().doubleValue() + 1.0d);
        if (iZzb <= 1000000) {
            zzhVar.zzc("runtime.counter", new zzai(Double.valueOf(iZzb)));
            return iZzb;
        }
        e.f("Instructions allowed exceeded");
        return 0;
    }

    public static zzbv zza(String str) {
        zzbv zzbvVarZza = (str == null || str.isEmpty()) ? null : zzbv.zza(Integer.parseInt(str));
        if (zzbvVarZza != null) {
            return zzbvVarZza;
        }
        c.t(w.k("Unsupported commandId ", str));
        return null;
    }

    public static Object zza(zzaq zzaqVar) {
        if (zzaq.zzd.equals(zzaqVar)) {
            return null;
        }
        if (zzaq.zzc.equals(zzaqVar)) {
            return "";
        }
        if (zzaqVar instanceof zzap) {
            return zza((zzap) zzaqVar);
        }
        if (zzaqVar instanceof zzaf) {
            ArrayList arrayList = new ArrayList();
            Iterator<zzaq> it = ((zzaf) zzaqVar).iterator();
            while (it.hasNext()) {
                Object objZza = zza(it.next());
                if (objZza != null) {
                    arrayList.add(objZza);
                }
            }
            return arrayList;
        }
        if (!zzaqVar.zze().isNaN()) {
            return zzaqVar.zze();
        }
        return zzaqVar.zzf();
    }

    public static Map<String, Object> zza(zzap zzapVar) {
        HashMap map = new HashMap();
        for (String str : zzapVar.zza()) {
            Object objZza = zza(zzapVar.zza(str));
            if (objZza != null) {
                map.put(str, objZza);
            }
        }
        return map;
    }

    public static void zza(zzbv zzbvVar, int i2, List<zzaq> list) {
        zza(zzbvVar.name(), i2, list);
    }

    public static void zza(String str, int i2, List<zzaq> list) {
        if (list.size() == i2) {
            return;
        }
        d.e(str, i2, " operation requires ", " parameters found ", list.size());
    }

    public static double zza(double d2) {
        if (Double.isNaN(d2)) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (Double.isInfinite(d2) || d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 == -0.0d) {
            return d2;
        }
        return Math.floor(Math.abs(d2)) * ((double) (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : -1));
    }
}
