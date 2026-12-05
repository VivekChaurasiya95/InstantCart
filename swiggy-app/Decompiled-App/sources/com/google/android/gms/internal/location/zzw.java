package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzw {
    public final q removeActivityUpdates(n nVar, PendingIntent pendingIntent) {
        return ((f0) nVar).b.doWrite(new zzu(this, nVar, pendingIntent));
    }

    public final q requestActivityUpdates(n nVar, long j2, PendingIntent pendingIntent) {
        return ((f0) nVar).b.doWrite(new zzt(this, nVar, j2, pendingIntent));
    }
}
