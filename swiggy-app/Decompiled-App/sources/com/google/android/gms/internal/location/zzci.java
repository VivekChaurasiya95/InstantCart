package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzci extends zzl {
    final /* synthetic */ i zza;

    public zzci(i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.location.zzm
    public final void zzb(int i2, String[] strArr) {
        if (i2 != 0 && (i2 < 1000 || i2 >= 1006)) {
            i2 = 13;
        }
        b.G0(new Status(i2, null, null, null), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzm
    public final void zzc(int i2, PendingIntent pendingIntent) {
        if (i2 != 0 && (i2 < 1000 || i2 >= 1006)) {
            i2 = 13;
        }
        b.G0(new Status(i2, null, null, null), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzm
    public final void zzd(int i2, String[] strArr) {
        if (i2 != 0 && (i2 < 1000 || i2 >= 1006)) {
            i2 = 13;
        }
        b.G0(new Status(i2, null, null, null), null, this.zza);
    }
}
