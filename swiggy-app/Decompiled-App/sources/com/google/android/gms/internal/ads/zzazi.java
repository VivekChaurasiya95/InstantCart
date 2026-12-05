package com.google.android.gms.internal.ads;

import com.google.ads.mediation.b;
import com.google.android.gms.ads.admanager.e;
import com.google.android.gms.ads.internal.client.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzazi extends q0 {
    private final e zza;

    public zzazi(e eVar) {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
        this.zza = eVar;
    }

    public final e zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.r0
    public final void zzc(String str, String str2) {
        b bVar = (b) this.zza;
        bVar.b.zzb(bVar.f16602a, str, str2);
    }
}
