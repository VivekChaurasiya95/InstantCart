package com.google.android.gms.internal.time;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzex extends zzfb {
    private final Map zza;
    private final Map zzb;
    private final zzez zzc;
    private final zzey zzd;

    public /* synthetic */ zzex(zzew zzewVar, zzfa zzfaVar) {
        HashMap map = new HashMap();
        this.zza = map;
        HashMap map2 = new HashMap();
        this.zzb = map2;
        map.putAll(zzewVar.zzc);
        map2.putAll(zzewVar.zzd);
        this.zzc = zzewVar.zze;
        this.zzd = zzewVar.zzf;
    }

    @Override // com.google.android.gms.internal.time.zzfb
    public final void zza(zzdq zzdqVar, Object obj, Object obj2) {
        zzez zzezVar = (zzez) this.zza.get(zzdqVar);
        if (zzezVar != null) {
            zzezVar.zza(zzdqVar, obj, obj2);
        } else {
            this.zzc.zza(zzdqVar, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.time.zzfb
    public final void zzb(zzdq zzdqVar, Iterator it, Object obj) {
        zzey zzeyVar = (zzey) this.zzb.get(zzdqVar);
        if (zzeyVar != null) {
            zzeyVar.zza(zzdqVar, it, obj);
        } else if (this.zzd != null && !this.zza.containsKey(zzdqVar)) {
            this.zzd.zza(zzdqVar, it, obj);
        } else {
            while (it.hasNext()) {
                zza(zzdqVar, it.next(), obj);
            }
        }
    }
}
