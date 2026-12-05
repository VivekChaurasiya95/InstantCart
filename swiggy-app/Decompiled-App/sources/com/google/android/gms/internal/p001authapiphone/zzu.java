package com.google.android.gms.internal.p001authapiphone;

import com.facebook.appevents.f;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzu extends i {
    final /* synthetic */ com.google.android.gms.tasks.i zza;

    public zzu(zzv zzvVar, com.google.android.gms.tasks.i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.j
    public final void onResult(Status status) {
        int i2 = status.f20591a;
        com.google.android.gms.tasks.i iVar = this.zza;
        if (i2 == 6) {
            iVar.c(f.t(status));
        } else {
            b.G0(status, null, iVar);
        }
    }
}
