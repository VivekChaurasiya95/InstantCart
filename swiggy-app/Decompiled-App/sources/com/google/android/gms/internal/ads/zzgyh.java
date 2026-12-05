package com.google.android.gms.internal.ads;

import com.google.gson.internal.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzgyh {
    private static final zzgyh zzb = new zzgyh(true);
    final zzhbe zza = new zzhaz();
    private boolean zzc;
    private boolean zzd;

    private zzgyh(boolean z) {
        zzg();
        zzg();
    }

    public static int zza(zzhbv zzhbvVar, int i2, Object obj) {
        int iZzD = zzgxx.zzD(i2 << 3);
        if (zzhbvVar == zzhbv.zzj) {
            byte[] bArr = zzgzf.zzb;
            if (((zzhad) obj) instanceof zzgwu) {
                throw null;
            }
            iZzD += iZzD;
        }
        return iZzD + zzb(zzhbvVar, obj);
    }

    public static int zzb(zzhbv zzhbvVar, Object obj) {
        int iZzd;
        int iZzD;
        zzhbv zzhbvVar2 = zzhbv.zza;
        zzhbw zzhbwVar = zzhbw.INT;
        switch (zzhbvVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i2 = zzgxx.zzf;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i3 = zzgxx.zzf;
                return 4;
            case 2:
                return zzgxx.zzE(((Long) obj).longValue());
            case 3:
                return zzgxx.zzE(((Long) obj).longValue());
            case 4:
                return zzgxx.zzE(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i4 = zzgxx.zzf;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                int i5 = zzgxx.zzf;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                int i6 = zzgxx.zzf;
                return 1;
            case 8:
                if (!(obj instanceof zzgxk)) {
                    return zzgxx.zzC((String) obj);
                }
                int i7 = zzgxx.zzf;
                iZzd = ((zzgxk) obj).zzd();
                iZzD = zzgxx.zzD(iZzd);
                break;
                break;
            case 9:
                int i8 = zzgxx.zzf;
                return ((zzhad) obj).zzaY();
            case 10:
                if (!(obj instanceof zzgzn)) {
                    return zzgxx.zzz((zzhad) obj);
                }
                int i9 = zzgxx.zzf;
                iZzd = ((zzgzn) obj).zza();
                iZzD = zzgxx.zzD(iZzd);
                break;
                break;
            case 11:
                if (!(obj instanceof zzgxk)) {
                    int i10 = zzgxx.zzf;
                    iZzd = ((byte[]) obj).length;
                    iZzD = zzgxx.zzD(iZzd);
                } else {
                    int i11 = zzgxx.zzf;
                    iZzd = ((zzgxk) obj).zzd();
                    iZzD = zzgxx.zzD(iZzd);
                }
                break;
            case 12:
                return zzgxx.zzD(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzgyw ? zzgxx.zzE(((zzgyw) obj).zza()) : zzgxx.zzE(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i12 = zzgxx.zzf;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i13 = zzgxx.zzf;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzgxx.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzgxx.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return iZzD + iZzd;
    }

    public static int zzc(zzgyg zzgygVar, Object obj) {
        zzhbv zzhbvVarZzb = zzgygVar.zzb();
        int iZza = zzgygVar.zza();
        if (!zzgygVar.zze()) {
            return zza(zzhbvVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i2 = 0;
        if (!zzgygVar.zzd()) {
            int iZza2 = 0;
            while (i2 < size) {
                iZza2 += zza(zzhbvVarZzb, iZza, list.get(i2));
                i2++;
            }
            return iZza2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iZzb = 0;
        while (i2 < size) {
            iZzb += zzb(zzhbvVarZzb, list.get(i2));
            i2++;
        }
        return zzgxx.zzD(iZzb) + zzgxx.zzD(iZza << 3) + iZzb;
    }

    public static zzgyh zze() {
        return zzb;
    }

    private static boolean zzj(Map.Entry entry) {
        zzgyg zzgygVar = (zzgyg) entry.getKey();
        if (zzgygVar.zzc() != zzhbw.MESSAGE) {
            return true;
        }
        if (!zzgygVar.zze()) {
            return zzk(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!zzk(list.get(i2))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzk(Object obj) {
        if (obj instanceof zzhae) {
            return ((zzhae) obj).zzbw();
        }
        if (obj instanceof zzgzn) {
            return true;
        }
        c.t("Wrong object type used with protocol message reflection.");
        return false;
    }

    private static final int zzl(Map.Entry entry) {
        int i2;
        int iZzD;
        int iZzz;
        zzgyg zzgygVar = (zzgyg) entry.getKey();
        Object value = entry.getValue();
        if (zzgygVar.zzc() != zzhbw.MESSAGE || zzgygVar.zze() || zzgygVar.zzd()) {
            return zzc(zzgygVar, value);
        }
        if (value instanceof zzgzn) {
            int iZza = ((zzgyg) entry.getKey()).zza();
            int iZzD2 = zzgxx.zzD(8);
            i2 = iZzD2 + iZzD2;
            iZzD = zzgxx.zzD(iZza) + zzgxx.zzD(16);
            int iZzD3 = zzgxx.zzD(24);
            int iZza2 = ((zzgzn) value).zza();
            iZzz = a.a(iZza2, iZza2, iZzD3);
        } else {
            int iZza3 = ((zzgyg) entry.getKey()).zza();
            int iZzD4 = zzgxx.zzD(8);
            i2 = iZzD4 + iZzD4;
            iZzD = zzgxx.zzD(iZza3) + zzgxx.zzD(16);
            iZzz = zzgxx.zzz((zzhad) value) + zzgxx.zzD(24);
        }
        return i2 + iZzD + iZzz;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static final void zzm(zzgyg zzgygVar, Object obj) {
        boolean z;
        zzgygVar.zzb();
        byte[] bArr = zzgzf.zzb;
        obj.getClass();
        zzhbv zzhbvVar = zzhbv.zza;
        zzhbw zzhbwVar = zzhbw.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof zzgxk) || (obj instanceof byte[])) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzgyw)) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof zzhad) || (obj instanceof zzgzn)) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
            default:
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzgygVar.zza()), zzgygVar.zzb().zza(), obj.getClass().getName()});
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzgyh zzgyhVar = new zzgyh();
        zzhbe zzhbeVar = this.zza;
        int iZzc = zzhbeVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            Map.Entry entryZzg = zzhbeVar.zzg(i2);
            zzgyhVar.zzh((zzgyg) ((zzhba) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzhbeVar.zzd()) {
            zzgyhVar.zzh((zzgyg) entry.getKey(), entry.getValue());
        }
        zzgyhVar.zzd = this.zzd;
        return zzgyhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzgyh) {
            return this.zza.equals(((zzgyh) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzhbe zzhbeVar = this.zza;
        int iZzc = zzhbeVar.zzc();
        int iZzl = 0;
        for (int i2 = 0; i2 < iZzc; i2++) {
            iZzl += zzl(zzhbeVar.zzg(i2));
        }
        Iterator it = zzhbeVar.zzd().iterator();
        while (it.hasNext()) {
            iZzl += zzl((Map.Entry) it.next());
        }
        return iZzl;
    }

    public final Iterator zzf() {
        zzhbe zzhbeVar = this.zza;
        if (zzhbeVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzd ? new zzgzl(zzhbeVar.entrySet().iterator()) : zzhbeVar.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc) {
            return;
        }
        zzhbe zzhbeVar = this.zza;
        int iZzc = zzhbeVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            Object value = zzhbeVar.zzg(i2).getValue();
            if (value instanceof zzgys) {
                ((zzgys) value).zzbU();
            }
        }
        Iterator it = zzhbeVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzgys) {
                ((zzgys) value2).zzbU();
            }
        }
        zzhbeVar.zza();
        this.zzc = true;
    }

    public final void zzh(zzgyg zzgygVar, Object obj) {
        if (!zzgygVar.zze()) {
            zzm(zzgygVar, obj);
        } else {
            if (!(obj instanceof List)) {
                c.t("Wrong object type used with protocol message reflection.");
                return;
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                Object obj2 = list.get(i2);
                zzm(zzgygVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzgzn) {
            this.zzd = true;
        }
        this.zza.put(zzgygVar, obj);
    }

    public final boolean zzi() {
        zzhbe zzhbeVar = this.zza;
        int iZzc = zzhbeVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            if (!zzj(zzhbeVar.zzg(i2))) {
                return false;
            }
        }
        Iterator it = zzhbeVar.zzd().iterator();
        while (it.hasNext()) {
            if (!zzj((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzgyh() {
    }
}
