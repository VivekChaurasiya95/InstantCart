package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.util.b;
import com.google.android.gms.common.util.c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrp {
    final Map zza;
    private final Context zzb;
    private final zzse zzc;
    private final b zzd;
    private final Map zze;

    public zzrp(Context context) {
        HashMap map = new HashMap();
        zzse zzseVar = new zzse(context);
        this.zza = new HashMap();
        this.zzb = context;
        this.zzd = c.f20892a;
        this.zzc = zzseVar;
        this.zze = map;
    }
}
