package com.google.android.gms.internal.measurement;

import com.google.gson.internal.c;
import defpackage.w;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbq extends zzay {
    @Override // com.google.android.gms.internal.measurement.zzay
    public final zzaq zza(String str, zzh zzhVar, List<zzaq> list) {
        if (str == null || str.isEmpty() || !zzhVar.zzb(str)) {
            c.t(w.k("Command not found: ", str));
            return null;
        }
        zzaq zzaqVarZza = zzhVar.zza(str);
        if (zzaqVarZza instanceof zzal) {
            return ((zzal) zzaqVarZza).zza(zzhVar, list);
        }
        c.t(w.D("Function ", str, " is not defined"));
        return null;
    }
}
