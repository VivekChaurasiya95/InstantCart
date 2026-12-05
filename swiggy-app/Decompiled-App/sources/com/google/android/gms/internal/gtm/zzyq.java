package com.google.android.gms.internal.gtm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzyq extends zzyu {
    private static final Class zza = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public /* synthetic */ zzyq(zzyp zzypVar) {
        super(null);
    }

    private static List zzf(Object obj, long j2, int i2) {
        List listZzd;
        List list = (List) zzaau.zzf(obj, j2);
        if (list.isEmpty()) {
            if (list instanceof zzyo) {
                listZzd = new zzyn(i2);
            } else {
                listZzd = ((list instanceof zzzo) && (list instanceof zzyd)) ? ((zzyd) list).zzd(i2) : new ArrayList(i2);
            }
            zzaau.zzs(obj, j2, listZzd);
            return listZzd;
        }
        if (zza.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i2);
            arrayList.addAll(list);
            zzaau.zzs(obj, j2, arrayList);
            return arrayList;
        }
        if (list instanceof zzaap) {
            zzyn zzynVar = new zzyn(list.size() + i2);
            zzynVar.addAll(zzynVar.size(), (zzaap) list);
            zzaau.zzs(obj, j2, zzynVar);
            return zzynVar;
        }
        if ((list instanceof zzzo) && (list instanceof zzyd)) {
            zzyd zzydVar = (zzyd) list;
            if (!zzydVar.zzc()) {
                zzyd zzydVarZzd = zzydVar.zzd(list.size() + i2);
                zzaau.zzs(obj, j2, zzydVarZzd);
                return zzydVarZzd;
            }
        }
        return list;
    }

    @Override // com.google.android.gms.internal.gtm.zzyu
    public final List zza(Object obj, long j2) {
        return zzf(obj, j2, 10);
    }

    @Override // com.google.android.gms.internal.gtm.zzyu
    public final void zzb(Object obj, long j2) {
        Object objUnmodifiableList;
        List list = (List) zzaau.zzf(obj, j2);
        if (list instanceof zzyo) {
            objUnmodifiableList = ((zzyo) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzzo) && (list instanceof zzyd)) {
                zzyd zzydVar = (zzyd) list;
                if (zzydVar.zzc()) {
                    zzydVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzaau.zzs(obj, j2, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.gtm.zzyu
    public final void zzc(Object obj, Object obj2, long j2) {
        List list = (List) zzaau.zzf(obj2, j2);
        List listZzf = zzf(obj, j2, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzaau.zzs(obj, j2, list);
    }

    private zzyq() {
        super(null);
    }
}
