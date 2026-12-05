package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
final class zzapy {
    public static final /* synthetic */ int zza = 0;
    private static final zzaqi zzb;

    static {
        int i2 = zzand.zza;
        zzb = new zzaqk();
    }

    public static zzaqi zza() {
        return zzb;
    }

    public static Object zzb(Object obj, int i2, int i3, Object obj2, zzaqi zzaqiVar) {
        Object obj3 = obj2;
        if (obj2 == null) {
            zzaoo zzaooVar = (zzaoo) obj;
            zzaqj zzaqjVar = zzaooVar.zzc;
            obj3 = zzaqjVar;
            if (zzaqjVar == zzaqj.zza()) {
                zzaqj zzaqjVarZzd = zzaqj.zzd();
                zzaooVar.zzc = zzaqjVarZzd;
                obj3 = zzaqjVarZzd;
            }
        }
        ((zzaqj) obj3).zzh(i2 << 3, Long.valueOf(i3));
        return obj3;
    }

    public static void zzc(zzaoc zzaocVar, Object obj, Object obj2) {
        if (((zzaol) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzd(zzaqi zzaqiVar, Object obj, Object obj2) {
        zzaoo zzaooVar = (zzaoo) obj;
        zzaqj zzaqjVarZzc = zzaooVar.zzc;
        zzaqj zzaqjVar = ((zzaoo) obj2).zzc;
        if (!zzaqj.zza().equals(zzaqjVar)) {
            if (zzaqj.zza().equals(zzaqjVarZzc)) {
                zzaqjVarZzc = zzaqj.zzc(zzaqjVarZzc, zzaqjVar);
            } else {
                zzaqjVarZzc.zzb(zzaqjVar);
            }
        }
        zzaooVar.zzc = zzaqjVarZzc;
    }

    public static boolean zze(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
