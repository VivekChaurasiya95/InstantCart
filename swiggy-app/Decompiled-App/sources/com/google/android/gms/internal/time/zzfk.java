package com.google.android.gms.internal.time;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzfk extends zzfm {
    private final Map zza;

    public /* synthetic */ zzfk(zzet zzetVar, zzet zzetVar2, zzfl zzflVar) {
        super(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzd(linkedHashMap, zzetVar);
        zzd(linkedHashMap, zzetVar2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((zzdq) entry.getKey()).zzi()) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.zza = Collections.unmodifiableMap(linkedHashMap);
    }

    private static void zzd(Map map, zzet zzetVar) {
        for (int i2 = 0; i2 < zzetVar.zza(); i2++) {
            zzdq zzdqVarZzb = zzetVar.zzb(i2);
            Object obj = map.get(zzdqVarZzb);
            if (zzdqVarZzb.zzi()) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(zzdqVarZzb, arrayList);
                }
                arrayList.add(zzdqVarZzb.zze(zzetVar.zzd(i2)));
            } else {
                map.put(zzdqVarZzb, zzdqVarZzb.zze(zzetVar.zzd(i2)));
            }
        }
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final int zza() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final Set zzb() {
        return this.zza.keySet();
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final void zzc(zzfb zzfbVar, Object obj) {
        for (Map.Entry entry : this.zza.entrySet()) {
            zzdq zzdqVar = (zzdq) entry.getKey();
            Object value = entry.getValue();
            if (zzdqVar.zzi()) {
                zzfbVar.zzb(zzdqVar, ((List) value).iterator(), obj);
            } else {
                zzfbVar.zza(zzdqVar, value, obj);
            }
        }
    }
}
