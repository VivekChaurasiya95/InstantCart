package com.google.android.gms.internal.gtm;

import com.google.gson.internal.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzxk {
    private static final zzxk zzb = new zzxk(true);
    final zzaag zza = new zzzw(16);
    private boolean zzc;
    private boolean zzd;

    private zzxk(boolean z) {
        zzi();
        zzi();
    }

    public static int zza(zzaba zzabaVar, int i2, Object obj) {
        int iZzd;
        int iZzD;
        int iZzD2 = zzuq.zzD(i2 << 3);
        if (zzabaVar == zzaba.zzj) {
            byte[] bArr = zzye.zzd;
            if (((zzzg) obj) instanceof zztm) {
                throw null;
            }
            iZzD2 += iZzD2;
        }
        zzabb zzabbVar = zzabb.INT;
        int iZzE = 4;
        switch (zzabaVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iZzE = 8;
                return iZzD2 + iZzE;
            case 1:
                ((Float) obj).getClass();
                return iZzD2 + iZzE;
            case 2:
                iZzE = zzuq.zzE(((Long) obj).longValue());
                return iZzD2 + iZzE;
            case 3:
                iZzE = zzuq.zzE(((Long) obj).longValue());
                return iZzD2 + iZzE;
            case 4:
                iZzE = zzuq.zzz(((Integer) obj).intValue());
                return iZzD2 + iZzE;
            case 5:
                ((Long) obj).getClass();
                iZzE = 8;
                return iZzD2 + iZzE;
            case 6:
                ((Integer) obj).getClass();
                return iZzD2 + iZzE;
            case 7:
                ((Boolean) obj).getClass();
                iZzE = 1;
                return iZzD2 + iZzE;
            case 8:
                if (obj instanceof zzud) {
                    iZzd = ((zzud) obj).zzd();
                    iZzD = zzuq.zzD(iZzd);
                    iZzE = iZzD + iZzd;
                } else {
                    iZzE = zzuq.zzC((String) obj);
                }
                return iZzD2 + iZzE;
            case 9:
                iZzE = ((zzzg) obj).zzX();
                return iZzD2 + iZzE;
            case 10:
                if (obj instanceof zzyl) {
                    iZzd = ((zzyl) obj).zza();
                    iZzD = zzuq.zzD(iZzd);
                    iZzE = iZzD + iZzd;
                } else {
                    iZzE = zzuq.zzA((zzzg) obj);
                }
                return iZzD2 + iZzE;
            case 11:
                if (obj instanceof zzud) {
                    iZzd = ((zzud) obj).zzd();
                    iZzD = zzuq.zzD(iZzd);
                } else {
                    iZzd = ((byte[]) obj).length;
                    iZzD = zzuq.zzD(iZzd);
                }
                iZzE = iZzD + iZzd;
                return iZzD2 + iZzE;
            case 12:
                iZzE = zzuq.zzD(((Integer) obj).intValue());
                return iZzD2 + iZzE;
            case 13:
                iZzE = obj instanceof zzxx ? zzuq.zzz(((zzxx) obj).zza()) : zzuq.zzz(((Integer) obj).intValue());
                return iZzD2 + iZzE;
            case 14:
                ((Integer) obj).getClass();
                return iZzD2 + iZzE;
            case 15:
                ((Long) obj).getClass();
                iZzE = 8;
                return iZzD2 + iZzE;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iZzE = zzuq.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iZzD2 + iZzE;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iZzE = zzuq.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iZzD2 + iZzE;
            default:
                a.s("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static int zzb(zzxj zzxjVar, Object obj) {
        zzaba zzabaVarZzd = zzxjVar.zzd();
        int iZza = zzxjVar.zza();
        if (!zzxjVar.zzg()) {
            return zza(zzabaVarZzd, iZza, obj);
        }
        zzxjVar.zzf();
        Iterator it = ((List) obj).iterator();
        int iZza2 = 0;
        while (it.hasNext()) {
            iZza2 += zza(zzabaVarZzd, iZza, it.next());
        }
        return iZza2;
    }

    public static zzxk zze() {
        return zzb;
    }

    private static Object zzn(Object obj) {
        if (obj instanceof zzzl) {
            return ((zzzl) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzo(Map.Entry entry) {
        zzzg zzzgVarZzD;
        zzxj zzxjVar = (zzxj) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzyl) {
            throw null;
        }
        if (zzxjVar.zzg()) {
            Object objZzf = zzf(zzxjVar);
            if (objZzf == null) {
                objZzf = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZzf).add(zzn(it.next()));
            }
            this.zza.put(zzxjVar, objZzf);
            return;
        }
        if (zzxjVar.zze() != zzabb.MESSAGE) {
            this.zza.put(zzxjVar, zzn(value));
            return;
        }
        Object objZzf2 = zzf(zzxjVar);
        if (objZzf2 == null) {
            this.zza.put(zzxjVar, zzn(value));
            return;
        }
        if (objZzf2 instanceof zzzl) {
            zzzgVarZzD = zzxjVar.zzc((zzzl) objZzf2, (zzzl) value);
        } else {
            zzzf zzzfVarZzav = ((zzzg) objZzf2).zzav();
            zzxjVar.zzb(zzzfVarZzav, (zzzg) value);
            zzzgVarZzD = zzzfVarZzav.zzD();
        }
        this.zza.put(zzxjVar, zzzgVarZzD);
    }

    private static boolean zzp(Map.Entry entry) {
        zzxj zzxjVar = (zzxj) entry.getKey();
        if (zzxjVar.zze() != zzabb.MESSAGE) {
            return true;
        }
        if (!zzxjVar.zzg()) {
            return zzq(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!zzq(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzq(Object obj) {
        if (obj instanceof zzzh) {
            return ((zzzh) obj).zzay();
        }
        if (obj instanceof zzyl) {
            return true;
        }
        c.t("Wrong object type used with protocol message reflection.");
        return false;
    }

    private static final int zzr(Map.Entry entry) {
        zzxj zzxjVar = (zzxj) entry.getKey();
        Object value = entry.getValue();
        if (zzxjVar.zze() != zzabb.MESSAGE || zzxjVar.zzg()) {
            return zzb(zzxjVar, value);
        }
        zzxjVar.zzf();
        if (!(value instanceof zzyl)) {
            int iZzD = zzuq.zzD(((zzxj) entry.getKey()).zza());
            int iZzD2 = zzuq.zzD(24) + zzuq.zzA((zzzg) value);
            int iZzD3 = zzuq.zzD(16);
            int iZzD4 = zzuq.zzD(8);
            return androidx.activity.a.a(iZzD3, iZzD, iZzD4 + iZzD4, iZzD2);
        }
        int iZzD5 = zzuq.zzD(((zzxj) entry.getKey()).zza());
        int iZza = ((zzyl) value).zza();
        int iZzD6 = zzuq.zzD(iZza) + iZza;
        int iZzD7 = zzuq.zzD(24);
        int iZzD8 = zzuq.zzD(16);
        int iZzD9 = zzuq.zzD(8);
        return iZzD7 + iZzD6 + iZzD8 + iZzD5 + iZzD9 + iZzD9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static final void zzs(zzxj zzxjVar, Object obj) {
        boolean z;
        zzxjVar.zzd();
        byte[] bArr = zzye.zzd;
        obj.getClass();
        zzaba zzabaVar = zzaba.zza;
        zzabb zzabbVar = zzabb.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof zzud) || (obj instanceof byte[])) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzxx)) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof zzzg) || (obj instanceof zzyl)) {
                }
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
            default:
                a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzxjVar.zza()), zzxjVar.zzd().zza(), obj.getClass().getName()});
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzxk) {
            return this.zza.equals(((zzxk) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzc() {
        zzaag zzaagVar;
        int i2 = 0;
        int iZzr = 0;
        while (true) {
            int iZzb = this.zza.zzb();
            zzaagVar = this.zza;
            if (i2 >= iZzb) {
                break;
            }
            iZzr += zzr(zzaagVar.zzg(i2));
            i2++;
        }
        Iterator it = zzaagVar.zzc().iterator();
        while (it.hasNext()) {
            iZzr += zzr((Map.Entry) it.next());
        }
        return iZzr;
    }

    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzxk clone() {
        zzaag zzaagVar;
        zzxk zzxkVar = new zzxk();
        int i2 = 0;
        while (true) {
            int iZzb = this.zza.zzb();
            zzaagVar = this.zza;
            if (i2 >= iZzb) {
                break;
            }
            Map.Entry entryZzg = zzaagVar.zzg(i2);
            zzxkVar.zzk((zzxj) entryZzg.getKey(), entryZzg.getValue());
            i2++;
        }
        for (Map.Entry entry : zzaagVar.zzc()) {
            zzxkVar.zzk((zzxj) entry.getKey(), entry.getValue());
        }
        zzxkVar.zzd = this.zzd;
        return zzxkVar;
    }

    public final Object zzf(zzxj zzxjVar) {
        Object obj = this.zza.get(zzxjVar);
        if (obj instanceof zzyl) {
            throw null;
        }
        return obj;
    }

    public final Iterator zzg() {
        boolean z = this.zzd;
        zzaag zzaagVar = this.zza;
        return z ? new zzyk(zzaagVar.entrySet().iterator()) : zzaagVar.entrySet().iterator();
    }

    public final void zzh(zzxj zzxjVar, Object obj) {
        List arrayList;
        if (!((zzxs) zzxjVar).zzd) {
            c.t("addRepeatedField() can only be called on repeated fields.");
            return;
        }
        zzs(zzxjVar, obj);
        Object objZzf = zzf(zzxjVar);
        if (objZzf == null) {
            arrayList = new ArrayList();
            this.zza.put(zzxjVar, arrayList);
        } else {
            arrayList = (List) objZzf;
        }
        arrayList.add(obj);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.NoSuchElementException
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:970)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public final void zzi() {
        if (this.zzc) {
            return;
        }
        int i2 = 0;
        while (true) {
            int iZzb = this.zza.zzb();
            zzaag zzaagVar = this.zza;
            if (i2 >= iZzb) {
                zzaagVar.zza();
                this.zzc = true;
                return;
            } else {
                Map.Entry entryZzg = zzaagVar.zzg(i2);
                if (entryZzg.getValue() instanceof zzxv) {
                    ((zzxv) entryZzg.getValue()).zzal();
                }
                i2++;
            }
        }
    }

    public final void zzj(zzxk zzxkVar) {
        zzaag zzaagVar;
        int i2 = 0;
        while (true) {
            int iZzb = zzxkVar.zza.zzb();
            zzaagVar = zzxkVar.zza;
            if (i2 >= iZzb) {
                break;
            }
            zzo(zzaagVar.zzg(i2));
            i2++;
        }
        Iterator it = zzaagVar.zzc().iterator();
        while (it.hasNext()) {
            zzo((Map.Entry) it.next());
        }
    }

    public final void zzk(zzxj zzxjVar, Object obj) {
        if (!zzxjVar.zzg()) {
            zzs(zzxjVar, obj);
        } else {
            if (!(obj instanceof List)) {
                c.t("Wrong object type used with protocol message reflection.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                zzs(zzxjVar, arrayList.get(i2));
            }
            obj = arrayList;
        }
        if (obj instanceof zzyl) {
            this.zzd = true;
        }
        this.zza.put(zzxjVar, obj);
    }

    public final boolean zzl() {
        return this.zzc;
    }

    public final boolean zzm() {
        int i2 = 0;
        while (true) {
            int iZzb = this.zza.zzb();
            zzaag zzaagVar = this.zza;
            if (i2 >= iZzb) {
                Iterator it = zzaagVar.zzc().iterator();
                while (it.hasNext()) {
                    if (!zzp((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!zzp(zzaagVar.zzg(i2))) {
                return false;
            }
            i2++;
        }
    }

    private zzxk() {
    }
}
