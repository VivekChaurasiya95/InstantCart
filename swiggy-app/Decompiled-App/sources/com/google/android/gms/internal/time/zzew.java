package com.google.android.gms.internal.time;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzew {
    private static final zzez zza = new zzeu();
    private static final zzey zzb = new zzev();
    private final zzez zze;
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private zzey zzf = null;

    public final zzew zza(zzey zzeyVar) {
        this.zzf = zzeyVar;
        return this;
    }

    public final zzfb zzd() {
        return new zzex(this, null);
    }

    public final void zzg(zzdq zzdqVar) {
        zzhf.zza(zzdqVar, PayU3DS2Constants.KEY);
        if (!zzdqVar.zzi()) {
            zzez zzezVar = zza;
            zzhf.zza(zzdqVar, PayU3DS2Constants.KEY);
            this.zzd.remove(zzdqVar);
            this.zzc.put(zzdqVar, zzezVar);
            return;
        }
        zzey zzeyVar = zzb;
        zzhf.zza(zzdqVar, PayU3DS2Constants.KEY);
        zzhf.zzc(zzdqVar.zzi(), "key must be repeating");
        this.zzc.remove(zzdqVar);
        this.zzd.put(zzdqVar, zzeyVar);
    }
}
