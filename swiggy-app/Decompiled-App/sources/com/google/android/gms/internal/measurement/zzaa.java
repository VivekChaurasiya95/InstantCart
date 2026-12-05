package com.google.android.gms.internal.measurement;

import defpackage.e;
import defpackage.w;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaa {
    private final TreeMap<Integer, zzar> zza = new TreeMap<>();
    private final TreeMap<Integer, zzar> zzb = new TreeMap<>();

    public final void zza(zzh zzhVar, zzac zzacVar) {
        zzn zznVar = new zzn(zzacVar);
        for (Integer num : this.zza.keySet()) {
            zzad zzadVar = (zzad) zzacVar.zzb().clone();
            int iZza = zza(zzhVar, this.zza.get(num), zznVar);
            if (iZza == 2 || iZza == -1) {
                zzacVar.zzb(zzadVar);
            }
        }
        Iterator<Integer> it = this.zzb.keySet().iterator();
        while (it.hasNext()) {
            zza(zzhVar, this.zzb.get(it.next()), zznVar);
        }
    }

    public final void zza(String str, int i2, zzar zzarVar, String str2) {
        TreeMap<Integer, zzar> treeMap;
        if (CLConstants.CRED_SUB_TYPE_MANDATE_CREATE.equals(str2)) {
            treeMap = this.zzb;
        } else if ("edit".equals(str2)) {
            treeMap = this.zza;
        } else {
            e.f(w.k("Unknown callback type: ", str2));
            return;
        }
        if (treeMap.containsKey(Integer.valueOf(i2))) {
            i2 = treeMap.lastKey().intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i2), zzarVar);
    }

    private static int zza(zzh zzhVar, zzar zzarVar, zzaq zzaqVar) {
        zzaq zzaqVarZza = zzarVar.zza(zzhVar, Collections.singletonList(zzaqVar));
        if (zzaqVarZza instanceof zzai) {
            return zzg.zzb(zzaqVarZza.zze().doubleValue());
        }
        return -1;
    }
}
