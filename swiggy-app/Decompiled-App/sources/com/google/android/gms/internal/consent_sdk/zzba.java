package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.c;
import com.google.android.ump.g;
import com.google.android.ump.h;
import com.google.android.ump.i;

/* JADX INFO: loaded from: classes4.dex */
final class zzba implements i, h {
    private final i zza;
    private final h zzb;

    public /* synthetic */ zzba(i iVar, h hVar, zzbb zzbbVar) {
        this.zza = iVar;
        this.zzb = hVar;
    }

    @Override // com.google.android.ump.h
    public final void onConsentFormLoadFailure(g gVar) {
        this.zzb.onConsentFormLoadFailure(gVar);
    }

    @Override // com.google.android.ump.i
    public final void onConsentFormLoadSuccess(c cVar) {
        this.zza.onConsentFormLoadSuccess(cVar);
    }
}
