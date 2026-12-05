package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzh {
    private final zzh zza;
    private zzbb zzb;
    private Map<String, zzaq> zzc = new HashMap();
    private Map<String, Boolean> zzd = new HashMap();

    public zzh(zzh zzhVar, zzbb zzbbVar) {
        this.zza = zzhVar;
        this.zzb = zzbbVar;
    }

    public final zzaq zza(zzaf zzafVar) {
        zzaq zzaqVarZza = zzaq.zzc;
        Iterator<Integer> itZzg = zzafVar.zzg();
        while (itZzg.hasNext()) {
            zzaqVarZza = this.zzb.zza(this, zzafVar.zza(itZzg.next().intValue()));
            if (zzaqVarZza instanceof zzaj) {
                break;
            }
        }
        return zzaqVarZza;
    }

    public final boolean zzb(String str) {
        while (!this.zzc.containsKey(str)) {
            this = this.zza;
            if (this == null) {
                return false;
            }
        }
        return true;
    }

    public final void zzc(String str, zzaq zzaqVar) {
        zzh zzhVar;
        while (!this.zzc.containsKey(str) && (zzhVar = this.zza) != null && zzhVar.zzb(str)) {
            this = this.zza;
        }
        if (this.zzd.containsKey(str)) {
            return;
        }
        Map<String, zzaq> map = this.zzc;
        if (zzaqVar == null) {
            map.remove(str);
        } else {
            map.put(str, zzaqVar);
        }
    }

    public final void zzb(String str, zzaq zzaqVar) {
        zza(str, zzaqVar);
        this.zzd.put(str, Boolean.TRUE);
    }

    public final zzaq zza(zzaq zzaqVar) {
        return this.zzb.zza(this, zzaqVar);
    }

    public final zzh zza() {
        return new zzh(this, this.zzb);
    }

    public final zzaq zza(String str) {
        while (!this.zzc.containsKey(str)) {
            this = this.zza;
            if (this == null) {
                c.t(l.o(str, " is not defined"));
                return null;
            }
        }
        return this.zzc.get(str);
    }

    public final void zza(String str, zzaq zzaqVar) {
        if (this.zzd.containsKey(str)) {
            return;
        }
        Map<String, zzaq> map = this.zzc;
        if (zzaqVar == null) {
            map.remove(str);
        } else {
            map.put(str, zzaqVar);
        }
    }
}
