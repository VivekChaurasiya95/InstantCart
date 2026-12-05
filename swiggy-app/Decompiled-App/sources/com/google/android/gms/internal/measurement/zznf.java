package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class zznf {
    private static final zznx<?, ?> zza = new zznz();

    public static <UT, UB> UB zza(Object obj, int i2, List<Integer> list, zzlg zzlgVar, UB ub, zznx<UT, UB> zznxVar) {
        if (zzlgVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!zzlgVar.zza(iIntValue)) {
                    ub = (UB) zza(obj, i2, iIntValue, ub, zznxVar);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = list.get(i4);
            int iIntValue2 = num.intValue();
            if (zzlgVar.zza(iIntValue2)) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                ub = (UB) zza(obj, i2, iIntValue2, ub, zznxVar);
            }
        }
        if (i3 != size) {
            list.subList(i3, size).clear();
        }
        return ub;
    }

    public static int zzb(int i2, List<?> list) {
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzi = zzkl.zzi(i2) * size;
        if (!(list instanceof zzls)) {
            while (i3 < size) {
                Object obj = list.get(i3);
                iZzi = (obj instanceof zzjs ? zzkl.zzb((zzjs) obj) : zzkl.zzb((String) obj)) + iZzi;
                i3++;
            }
            return iZzi;
        }
        zzls zzlsVar = (zzls) list;
        while (i3 < size) {
            Object objZza = zzlsVar.zza(i3);
            iZzi = (objZza instanceof zzjs ? zzkl.zzb((zzjs) objZza) : zzkl.zzb((String) objZza)) + iZzi;
            i3++;
        }
        return iZzi;
    }

    public static int zzc(int i2, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzkl.zzf(i2, 0) * size;
    }

    public static int zzd(int i2, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzkl.zzc(i2, 0L) * size;
    }

    public static int zze(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlf)) {
            int iZzf = 0;
            while (i2 < size) {
                iZzf += zzkl.zzf(list.get(i2).intValue());
                i2++;
            }
            return iZzf;
        }
        zzlf zzlfVar = (zzlf) list;
        int iZzf2 = 0;
        while (i2 < size) {
            iZzf2 += zzkl.zzf(zzlfVar.zzb(i2));
            i2++;
        }
        return iZzf2;
    }

    public static int zzf(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlw)) {
            int iZzd = 0;
            while (i2 < size) {
                iZzd += zzkl.zzd(list.get(i2).longValue());
                i2++;
            }
            return iZzd;
        }
        zzlw zzlwVar = (zzlw) list;
        int iZzd2 = 0;
        while (i2 < size) {
            iZzd2 += zzkl.zzd(zzlwVar.zzb(i2));
            i2++;
        }
        return iZzd2;
    }

    public static int zzg(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlf)) {
            int iZzh = 0;
            while (i2 < size) {
                iZzh += zzkl.zzh(list.get(i2).intValue());
                i2++;
            }
            return iZzh;
        }
        zzlf zzlfVar = (zzlf) list;
        int iZzh2 = 0;
        while (i2 < size) {
            iZzh2 += zzkl.zzh(zzlfVar.zzb(i2));
            i2++;
        }
        return iZzh2;
    }

    public static int zzh(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlw)) {
            int iZzf = 0;
            while (i2 < size) {
                iZzf += zzkl.zzf(list.get(i2).longValue());
                i2++;
            }
            return iZzf;
        }
        zzlw zzlwVar = (zzlw) list;
        int iZzf2 = 0;
        while (i2 < size) {
            iZzf2 += zzkl.zzf(zzlwVar.zzb(i2));
            i2++;
        }
        return iZzf2;
    }

    public static int zzi(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlf)) {
            int iZzj = 0;
            while (i2 < size) {
                iZzj += zzkl.zzj(list.get(i2).intValue());
                i2++;
            }
            return iZzj;
        }
        zzlf zzlfVar = (zzlf) list;
        int iZzj2 = 0;
        while (i2 < size) {
            iZzj2 += zzkl.zzj(zzlfVar.zzb(i2));
            i2++;
        }
        return iZzj2;
    }

    public static int zzj(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlw)) {
            int iZzg = 0;
            while (i2 < size) {
                iZzg += zzkl.zzg(list.get(i2).longValue());
                i2++;
            }
            return iZzg;
        }
        zzlw zzlwVar = (zzlw) list;
        int iZzg2 = 0;
        while (i2 < size) {
            iZzg2 += zzkl.zzg(zzlwVar.zzb(i2));
            i2++;
        }
        return iZzg2;
    }

    public static void zzk(int i2, List<Integer> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzk(i2, list, z);
    }

    public static void zzl(int i2, List<Long> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzl(i2, list, z);
    }

    public static void zzm(int i2, List<Integer> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzm(i2, list, z);
    }

    public static void zzn(int i2, List<Long> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzn(i2, list, z);
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static void zzc(int i2, List<Integer> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzc(i2, list, z);
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static void zzd(int i2, List<Integer> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzd(i2, list, z);
    }

    public static int zze(int i2, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i2) * size) + zze(list);
    }

    public static int zzf(int i2, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzkl.zzi(i2) * list.size()) + zzf(list);
    }

    public static int zzg(int i2, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i2) * size) + zzg(list);
    }

    public static int zzh(int i2, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i2) * size) + zzh(list);
    }

    public static int zzi(int i2, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i2) * size) + zzi(list);
    }

    public static int zzj(int i2, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i2) * size) + zzj(list);
    }

    public static void zze(int i2, List<Long> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zze(i2, list, z);
    }

    public static void zzf(int i2, List<Float> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzf(i2, list, z);
    }

    public static void zzg(int i2, List<Integer> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzg(i2, list, z);
    }

    public static void zzh(int i2, List<Long> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzh(i2, list, z);
    }

    public static void zzi(int i2, List<Integer> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzi(i2, list, z);
    }

    public static void zzj(int i2, List<Long> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzj(i2, list, z);
    }

    public static int zzb(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlf)) {
            int iZzd = 0;
            while (i2 < size) {
                iZzd += zzkl.zzd(list.get(i2).intValue());
                i2++;
            }
            return iZzd;
        }
        zzlf zzlfVar = (zzlf) list;
        int iZzd2 = 0;
        while (i2 < size) {
            iZzd2 += zzkl.zzd(zzlfVar.zzb(i2));
            i2++;
        }
        return iZzd2;
    }

    public static int zzb(int i2, List<?> list, zznd<?> zzndVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzi = zzkl.zzi(i2) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj instanceof zzlt) {
                iZza = zzkl.zza((zzlt) obj);
            } else {
                iZza = zzkl.zza((zzml) obj, zzndVar);
            }
            iZzi = iZza + iZzi;
        }
        return iZzi;
    }

    public static int zzb(int i2, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzkl.zzi(i2) * size) + zzb(list);
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zza(int i2, List<zzjs> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzi = zzkl.zzi(i2) * size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzi += zzkl.zzb(list.get(i3));
        }
        return iZzi;
    }

    public static void zzb(int i2, List<Double> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzb(i2, list, z);
    }

    public static void zzb(int i2, List<?> list, zzos zzosVar, zznd<?> zzndVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzb(i2, list, (zznd) zzndVar);
    }

    public static int zza(int i2, List<zzml> list, zznd<?> zzndVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzb = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iZzb += zzkl.zzb(i2, list.get(i3), zzndVar);
        }
        return iZzb;
    }

    public static void zzb(int i2, List<String> list, zzos zzosVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zzb(i2, list);
    }

    public static int zza(int i2, Object obj, zznd<?> zzndVar) {
        if (obj instanceof zzlt) {
            return zzkl.zzb(i2, (zzlt) obj);
        }
        return zzkl.zzc(i2, (zzml) obj, zzndVar);
    }

    public static zznx<?, ?> zza() {
        return zza;
    }

    public static int zza(int i2, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzkl.zzb(i2, true) * size;
    }

    public static <UT, UB> UB zza(Object obj, int i2, int i3, UB ub, zznx<UT, UB> zznxVar) {
        if (ub == null) {
            ub = zznxVar.zzc(obj);
        }
        zznxVar.zzb(ub, i2, i3);
        return ub;
    }

    public static <T, FT extends zzkx<FT>> void zza(zzkr<FT> zzkrVar, T t, T t2) {
        zzkv<T> zzkvVarZza = zzkrVar.zza(t2);
        if (zzkvVarZza.zza.isEmpty()) {
            return;
        }
        zzkrVar.zzb(t).zza((zzkv) zzkvVarZza);
    }

    public static <T> void zza(zzme zzmeVar, T t, T t2, long j2) {
        zzny.zza(t, j2, zzmeVar.zza(zzny.zze(t, j2), zzny.zze(t2, j2)));
    }

    public static <T, UT, UB> void zza(zznx<UT, UB> zznxVar, T t, T t2) {
        zznxVar.zzc(t, zznxVar.zza(zznxVar.zzd(t), zznxVar.zzd(t2)));
    }

    public static void zza(Class<?> cls) {
        zzlc.class.isAssignableFrom(cls);
    }

    public static void zza(int i2, List<Boolean> list, zzos zzosVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zza(i2, list, z);
    }

    public static void zza(int i2, List<zzjs> list, zzos zzosVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zza(i2, list);
    }

    public static void zza(int i2, List<?> list, zzos zzosVar, zznd<?> zzndVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzosVar.zza(i2, list, (zznd) zzndVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
