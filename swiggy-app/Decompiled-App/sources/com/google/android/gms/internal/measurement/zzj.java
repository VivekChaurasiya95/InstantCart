package com.google.android.gms.internal.measurement;

import com.google.gson.internal.c;
import defpackage.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzj {
    public static zzaq zza(Object obj) {
        if (obj == null) {
            return zzaq.zzd;
        }
        if (obj instanceof String) {
            return new zzas((String) obj);
        }
        if (obj instanceof Double) {
            return new zzai((Double) obj);
        }
        if (obj instanceof Long) {
            return new zzai(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new zzai(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new zzag((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                c.t("Invalid value type");
                return null;
            }
            zzaf zzafVar = new zzaf();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzafVar.zza(zza(it.next()));
            }
            return zzafVar;
        }
        zzap zzapVar = new zzap();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            zzaq zzaqVarZza = zza(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                zzapVar.zza((String) string, zzaqVarZza);
            }
        }
        return zzapVar;
    }

    public static zzaq zza(zzhg.zzd zzdVar) {
        if (zzdVar == null) {
            return zzaq.zzc;
        }
        int i2 = zzi.zza[zzdVar.zzb().ordinal()];
        if (i2 == 1) {
            if (zzdVar.zzj()) {
                return new zzas(zzdVar.zze());
            }
            return zzaq.zzj;
        }
        if (i2 == 2) {
            if (zzdVar.zzi()) {
                return new zzai(Double.valueOf(zzdVar.zza()));
            }
            return new zzai(null);
        }
        if (i2 == 3) {
            if (zzdVar.zzh()) {
                return new zzag(Boolean.valueOf(zzdVar.zzg()));
            }
            return new zzag(null);
        }
        if (i2 != 4) {
            if (i2 != 5) {
                e.f("Invalid entity: ".concat(String.valueOf(zzdVar)));
                return null;
            }
            c.t("Unknown type found. Cannot convert entity");
            return null;
        }
        List<zzhg.zzd> listZzf = zzdVar.zzf();
        ArrayList arrayList = new ArrayList();
        Iterator<zzhg.zzd> it = listZzf.iterator();
        while (it.hasNext()) {
            arrayList.add(zza(it.next()));
        }
        return new zzat(zzdVar.zzd(), arrayList);
    }
}
