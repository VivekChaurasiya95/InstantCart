package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import com.google.android.ump.b;
import com.google.android.ump.c;
import com.google.android.ump.i;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zzbm implements i {
    public final /* synthetic */ Activity zza;
    public final /* synthetic */ b zzb;

    @Override // com.google.android.ump.i
    public final void onConsentFormLoadSuccess(c cVar) {
        cVar.show(this.zza, null);
    }
}
