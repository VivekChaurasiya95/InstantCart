package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkx;
import com.google.gson.internal.c;
import defpackage.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzkv<T extends zzkx<T>> {
    private static final zzkv<?> zzb = new zzkv<>(true);
    final zzne<T, Object> zza;
    private boolean zzc;
    private boolean zzd;

    private zzkv(boolean z) {
        this(new zznh());
        zze();
    }

    private static int zza(zzof zzofVar, Object obj) {
        switch (zzku.zzb[zzofVar.ordinal()]) {
            case 1:
                return zzkl.zza(((Double) obj).doubleValue());
            case 2:
                return zzkl.zza(((Float) obj).floatValue());
            case 3:
                return zzkl.zzd(((Long) obj).longValue());
            case 4:
                return zzkl.zzg(((Long) obj).longValue());
            case 5:
                return zzkl.zzf(((Integer) obj).intValue());
            case 6:
                return zzkl.zzc(((Long) obj).longValue());
            case 7:
                return zzkl.zze(((Integer) obj).intValue());
            case 8:
                return zzkl.zza(((Boolean) obj).booleanValue());
            case 9:
                return zzkl.zzb((zzml) obj);
            case 10:
                return obj instanceof zzlp ? zzkl.zza((zzlp) obj) : zzkl.zzc((zzml) obj);
            case 11:
                return obj instanceof zzjs ? zzkl.zzb((zzjs) obj) : zzkl.zzb((String) obj);
            case 12:
                return obj instanceof zzjs ? zzkl.zzb((zzjs) obj) : zzkl.zza((byte[]) obj);
            case 13:
                return zzkl.zzj(((Integer) obj).intValue());
            case 14:
                return zzkl.zzg(((Integer) obj).intValue());
            case 15:
                return zzkl.zze(((Long) obj).longValue());
            case 16:
                return zzkl.zzh(((Integer) obj).intValue());
            case 17:
                return zzkl.zzf(((Long) obj).longValue());
            case 18:
                return obj instanceof zzlh ? zzkl.zzd(((zzlh) obj).zza()) : zzkl.zzd(((Integer) obj).intValue());
            default:
                a.s("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof zzlp;
        if (key.zze()) {
            if (z) {
                e.f("Lazy fields can not be repeated");
                return;
            }
            Object objZza = zza((zzkx) key);
            List list = (List) value;
            int size = list.size();
            if (objZza == null) {
                objZza = new ArrayList(size);
            }
            List list2 = (List) objZza;
            for (int i2 = 0; i2 < size; i2++) {
                list2.add(zza(list.get(i2)));
            }
            this.zza.put(key, objZza);
            return;
        }
        if (key.zzc() != zzop.MESSAGE) {
            if (z) {
                e.f("Lazy fields must be message-valued");
                return;
            } else {
                this.zza.put(key, zza(value));
                return;
            }
        }
        Object objZza2 = zza((zzkx) key);
        if (objZza2 != null) {
            if (z) {
                throw new NoSuchMethodError();
            }
            this.zza.put(key, objZza2 instanceof zzmq ? key.zza((zzmq) objZza2, (zzmq) value) : key.zza(((zzml) objZza2).zzcj(), (zzml) value).zzai());
        } else {
            this.zza.put(key, zza(value));
            if (z) {
                this.zzd = true;
            }
        }
    }

    private static void zzc(T t, Object obj) {
        zzof zzofVarZzb = t.zzb();
        zzle.zza(obj);
        boolean z = true;
        switch (zzku.zza[zzofVarZzb.zzb().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzjs) && !(obj instanceof byte[])) {
                    z = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzlh)) {
                    z = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzml) && !(obj instanceof zzlp)) {
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        if (z) {
            return;
        }
        a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(t.zza()), t.zzb().zzb(), obj.getClass().getName()});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzne<T, Object> zzneVar;
        zzkv zzkvVar = new zzkv();
        int iZza = this.zza.zza();
        int i2 = 0;
        while (true) {
            zzneVar = this.zza;
            if (i2 >= iZza) {
                break;
            }
            Map.Entry<K, Object> entryZza = zzneVar.zza(i2);
            zzkvVar.zzb((zzkx) entryZza.getKey(), entryZza.getValue());
            i2++;
        }
        Iterator it = zzneVar.zzb().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzkvVar.zzb((zzkx) entry.getKey(), entry.getValue());
        }
        zzkvVar.zzd = this.zzd;
        return zzkvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzkv) {
            return this.zza.equals(((zzkv) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        boolean z = this.zzd;
        zzne<T, Object> zzneVar = this.zza;
        return z ? new zzlq(zzneVar.entrySet().iterator()) : zzneVar.entrySet().iterator();
    }

    public final void zze() {
        if (this.zzc) {
            return;
        }
        int iZza = this.zza.zza();
        int i2 = 0;
        while (true) {
            zzne<T, Object> zzneVar = this.zza;
            if (i2 >= iZza) {
                zzneVar.zzd();
                this.zzc = true;
                return;
            } else {
                Map.Entry<K, Object> entryZza = zzneVar.zza(i2);
                if (entryZza.getValue() instanceof zzlc) {
                    ((zzlc) entryZza.getValue()).zzcl();
                }
                i2++;
            }
        }
    }

    public final boolean zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        int iZza = this.zza.zza();
        int i2 = 0;
        while (true) {
            zzne<T, Object> zzneVar = this.zza;
            if (i2 >= iZza) {
                Iterator it = zzneVar.zzb().iterator();
                while (it.hasNext()) {
                    if (!zzc((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!zzc(zzneVar.zza(i2))) {
                return false;
            }
            i2++;
        }
    }

    private zzkv(zzne<T, Object> zzneVar) {
        this.zza = zzneVar;
        zze();
    }

    private zzkv() {
        this.zza = new zznh();
    }

    public final Iterator<Map.Entry<T, Object>> zzc() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        boolean z = this.zzd;
        zzne<T, Object> zzneVar = this.zza;
        if (z) {
            return new zzlq(zzneVar.zzc().iterator());
        }
        return zzneVar.zzc().iterator();
    }

    private static <T extends zzkx<T>> boolean zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() != zzop.MESSAGE) {
            return true;
        }
        if (key.zze()) {
            List list = (List) entry.getValue();
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!zzb(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        return zzb(entry.getValue());
    }

    public static <T extends zzkx<T>> zzkv<T> zzb() {
        return (zzkv<T>) zzb;
    }

    private final void zzb(T t, Object obj) {
        if (t.zze()) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj2 = list.get(i2);
                    zzc(t, obj2);
                    arrayList.add(obj2);
                }
                obj = arrayList;
            } else {
                c.t("Wrong object type used with protocol message reflection.");
                return;
            }
        } else {
            zzc(t, obj);
        }
        if (obj instanceof zzlp) {
            this.zzd = true;
        }
        this.zza.put(t, obj);
    }

    private static boolean zzb(Object obj) {
        if (obj instanceof zzmn) {
            return ((zzmn) obj).zzcn();
        }
        if (obj instanceof zzlp) {
            return true;
        }
        c.t("Wrong object type used with protocol message reflection.");
        return false;
    }

    public static int zza(zzof zzofVar, int i2, Object obj) {
        int iZzi = zzkl.zzi(i2);
        if (zzofVar == zzof.zzj) {
            zzle.zza((zzml) obj);
            iZzi <<= 1;
        }
        return iZzi + zza(zzofVar, obj);
    }

    public static int zza(zzkx<?> zzkxVar, Object obj) {
        zzof zzofVarZzb = zzkxVar.zzb();
        int iZza = zzkxVar.zza();
        if (zzkxVar.zze()) {
            List list = (List) obj;
            int size = list.size();
            int i2 = 0;
            if (!zzkxVar.zzd()) {
                int iZza2 = 0;
                while (i2 < size) {
                    iZza2 += zza(zzofVarZzb, iZza, list.get(i2));
                    i2++;
                }
                return iZza2;
            }
            if (list.isEmpty()) {
                return 0;
            }
            int iZza3 = 0;
            while (i2 < size) {
                iZza3 += zza(zzofVarZzb, list.get(i2));
                i2++;
            }
            return zzkl.zzj(iZza3) + zzkl.zzi(iZza) + iZza3;
        }
        return zza(zzofVarZzb, iZza, obj);
    }

    public final int zza() {
        zzne<T, Object> zzneVar;
        int iZza = this.zza.zza();
        int i2 = 0;
        int iZza2 = 0;
        while (true) {
            zzneVar = this.zza;
            if (i2 >= iZza) {
                break;
            }
            iZza2 += zza((Map.Entry) zzneVar.zza(i2));
            i2++;
        }
        Iterator it = zzneVar.zzb().iterator();
        while (it.hasNext()) {
            iZza2 += zza((Map.Entry) it.next());
        }
        return iZza2;
    }

    private static int zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzop.MESSAGE && !key.zze() && !key.zzd()) {
            if (value instanceof zzlp) {
                return zzkl.zza(entry.getKey().zza(), (zzlp) value);
            }
            return zzkl.zzb(entry.getKey().zza(), (zzml) value);
        }
        return zza((zzkx<?>) key, value);
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzmq) {
            return ((zzmq) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        if (obj instanceof zzlp) {
            throw new NoSuchMethodError();
        }
        return obj;
    }

    public final void zza(zzkv<T> zzkvVar) {
        zzne<T, Object> zzneVar;
        int iZza = zzkvVar.zza.zza();
        int i2 = 0;
        while (true) {
            zzneVar = zzkvVar.zza;
            if (i2 >= iZza) {
                break;
            }
            zzb((Map.Entry) zzneVar.zza(i2));
            i2++;
        }
        Iterator it = zzneVar.zzb().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    public static void zza(zzkl zzklVar, zzof zzofVar, int i2, Object obj) throws IOException {
        if (zzofVar == zzof.zzj) {
            zzml zzmlVar = (zzml) obj;
            zzle.zza(zzmlVar);
            zzklVar.zzc(i2, 3);
            zzmlVar.zza(zzklVar);
            zzklVar.zzc(i2, 4);
        }
        zzklVar.zzc(i2, zzofVar.zza());
        switch (zzku.zzb[zzofVar.ordinal()]) {
            case 1:
                zzklVar.zzb(((Double) obj).doubleValue());
                break;
            case 2:
                zzklVar.zzb(((Float) obj).floatValue());
                break;
            case 3:
                zzklVar.zzb(((Long) obj).longValue());
                break;
            case 4:
                zzklVar.zzb(((Long) obj).longValue());
                break;
            case 5:
                zzklVar.zzb(((Integer) obj).intValue());
                break;
            case 6:
                zzklVar.zza(((Long) obj).longValue());
                break;
            case 7:
                zzklVar.zza(((Integer) obj).intValue());
                break;
            case 8:
                zzklVar.zzb(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzml) obj).zza(zzklVar);
                break;
            case 10:
                zzklVar.zza((zzml) obj);
                break;
            case 11:
                if (obj instanceof zzjs) {
                    zzklVar.zza((zzjs) obj);
                } else {
                    zzklVar.zza((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzjs) {
                    zzklVar.zza((zzjs) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzklVar.zzb(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzklVar.zzc(((Integer) obj).intValue());
                break;
            case 14:
                zzklVar.zza(((Integer) obj).intValue());
                break;
            case 15:
                zzklVar.zza(((Long) obj).longValue());
                break;
            case 16:
                zzklVar.zzk(((Integer) obj).intValue());
                break;
            case 17:
                zzklVar.zzh(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzlh) {
                    zzklVar.zzb(((zzlh) obj).zza());
                } else {
                    zzklVar.zzb(((Integer) obj).intValue());
                }
                break;
        }
    }
}
