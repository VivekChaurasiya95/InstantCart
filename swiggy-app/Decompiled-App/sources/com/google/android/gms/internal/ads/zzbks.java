package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.h5.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbks extends zzbku {
    private final b zza;

    public zzbks(b bVar) {
        this.zza = bVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkv
    public final void zzb(String str) {
        this.zza.onH5AdsEvent(str);
    }
}
