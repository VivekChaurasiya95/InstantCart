package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class zzhay {
    public static final /* synthetic */ int zza = 0;
    private static final zzhbi zzb;

    static {
        int i2 = zzhan.zza;
        zzb = new zzhbk();
    }

    public static void zzA(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzu(i2, list, z);
    }

    public static void zzB(int i2, List list, zzhbx zzhbxVar, zzhaw zzhawVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((zzgxy) zzhbxVar).zzv(i2, list.get(i3), zzhawVar);
        }
    }

    public static void zzC(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzy(i2, list, z);
    }

    public static void zzD(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzA(i2, list, z);
    }

    public static void zzE(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzC(i2, list, z);
    }

    public static void zzF(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzE(i2, list, z);
    }

    public static void zzG(int i2, List list, zzhbx zzhbxVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzH(i2, list);
    }

    public static void zzH(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzJ(i2, list, z);
    }

    public static void zzI(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzL(i2, list, z);
    }

    public static boolean zzJ(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int zza(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgyt)) {
            int iZzE = 0;
            while (i2 < size) {
                iZzE += zzgxx.zzE(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzE;
        }
        zzgyt zzgytVar = (zzgyt) list;
        int iZzE2 = 0;
        while (i2 < size) {
            iZzE2 += zzgxx.zzE(zzgytVar.zzd(i2));
            i2++;
        }
        return iZzE2;
    }

    public static int zzb(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgxx.zzD(i2 << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgxx.zzD(i2 << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgyt)) {
            int iZzE = 0;
            while (i2 < size) {
                iZzE += zzgxx.zzE(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzE;
        }
        zzgyt zzgytVar = (zzgyt) list;
        int iZzE2 = 0;
        while (i2 < size) {
            iZzE2 += zzgxx.zzE(zzgytVar.zzd(i2));
            i2++;
        }
        return iZzE2;
    }

    public static int zzg(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgzs)) {
            int iZzE = 0;
            while (i2 < size) {
                iZzE += zzgxx.zzE(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzE;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        int iZzE2 = 0;
        while (i2 < size) {
            iZzE2 += zzgxx.zzE(zzgzsVar.zza(i2));
            i2++;
        }
        return iZzE2;
    }

    public static int zzh(int i2, Object obj, zzhaw zzhawVar) {
        int i3 = i2 << 3;
        if (!(obj instanceof zzgzo)) {
            return zzgxx.zzA((zzhad) obj, zzhawVar) + zzgxx.zzD(i3);
        }
        int iZzD = zzgxx.zzD(i3);
        int iZza = ((zzgzo) obj).zza();
        return a.a(iZza, iZza, iZzD);
    }

    public static int zzi(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgyt)) {
            int iZzD = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iZzD += zzgxx.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return iZzD;
        }
        zzgyt zzgytVar = (zzgyt) list;
        int iZzD2 = 0;
        while (i2 < size) {
            int iZzd = zzgytVar.zzd(i2);
            iZzD2 += zzgxx.zzD((iZzd >> 31) ^ (iZzd + iZzd));
            i2++;
        }
        return iZzD2;
    }

    public static int zzj(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgzs)) {
            int iZzE = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iZzE += zzgxx.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return iZzE;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        int iZzE2 = 0;
        while (i2 < size) {
            long jZza = zzgzsVar.zza(i2);
            iZzE2 += zzgxx.zzE((jZza >> 63) ^ (jZza + jZza));
            i2++;
        }
        return iZzE2;
    }

    public static int zzk(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgyt)) {
            int iZzD = 0;
            while (i2 < size) {
                iZzD += zzgxx.zzD(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzD;
        }
        zzgyt zzgytVar = (zzgyt) list;
        int iZzD2 = 0;
        while (i2 < size) {
            iZzD2 += zzgxx.zzD(zzgytVar.zzd(i2));
            i2++;
        }
        return iZzD2;
    }

    public static int zzl(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgzs)) {
            int iZzE = 0;
            while (i2 < size) {
                iZzE += zzgxx.zzE(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzE;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        int iZzE2 = 0;
        while (i2 < size) {
            iZzE2 += zzgxx.zzE(zzgzsVar.zza(i2));
            i2++;
        }
        return iZzE2;
    }

    public static zzhbi zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i2, List list, zzgyy zzgyyVar, Object obj2, zzhbi zzhbiVar) {
        if (zzgyyVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzgyyVar.zza(iIntValue)) {
                    obj2 = zzo(obj, i2, iIntValue, obj2, zzhbiVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) list.get(i4);
            int iIntValue2 = num.intValue();
            if (zzgyyVar.zza(iIntValue2)) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                obj2 = zzo(obj, i2, iIntValue2, obj2, zzhbiVar);
            }
        }
        if (i3 != size) {
            list.subList(i3, size).clear();
        }
        return obj2;
    }

    public static Object zzo(Object obj, int i2, int i3, Object obj2, zzhbi zzhbiVar) {
        if (obj2 == null) {
            obj2 = zzhbiVar.zza(obj);
        }
        zzhbiVar.zzh(obj2, i2, i3);
        return obj2;
    }

    public static void zzp(zzgyd zzgydVar, Object obj, Object obj2) {
        if (((zzgyo) obj2).zza.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzq(zzhbi zzhbiVar, Object obj, Object obj2) {
        zzgys zzgysVar = (zzgys) obj;
        zzhbj zzhbjVarZze = zzgysVar.zzt;
        zzhbj zzhbjVar = ((zzgys) obj2).zzt;
        if (!zzhbj.zzc().equals(zzhbjVar)) {
            if (zzhbj.zzc().equals(zzhbjVarZze)) {
                zzhbjVarZze = zzhbj.zze(zzhbjVarZze, zzhbjVar);
            } else {
                zzhbjVarZze.zzd(zzhbjVar);
            }
        }
        zzgysVar.zzt = zzhbjVarZze;
    }

    public static void zzr(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzc(i2, list, z);
    }

    public static void zzs(int i2, List list, zzhbx zzhbxVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zze(i2, list);
    }

    public static void zzt(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzg(i2, list, z);
    }

    public static void zzu(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzj(i2, list, z);
    }

    public static void zzv(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzl(i2, list, z);
    }

    public static void zzw(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzn(i2, list, z);
    }

    public static void zzx(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzp(i2, list, z);
    }

    public static void zzy(int i2, List list, zzhbx zzhbxVar, zzhaw zzhawVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((zzgxy) zzhbxVar).zzq(i2, list.get(i3), zzhawVar);
        }
    }

    public static void zzz(int i2, List list, zzhbx zzhbxVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhbxVar.zzs(i2, list, z);
    }
}
