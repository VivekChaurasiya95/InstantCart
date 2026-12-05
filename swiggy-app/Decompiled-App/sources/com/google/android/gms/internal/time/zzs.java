package com.google.android.gms.internal.time;

import com.google.android.gms.time.trustedtime.b;
import com.google.android.gms.time.trustedtime.c;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class zzs extends zzbb {
    public zzs(Executor executor, zzcb zzcbVar) {
        super(executor, zzcbVar);
    }

    @Override // com.google.android.gms.internal.time.zzbb
    public final /* synthetic */ void zza(Object obj, Object obj2) {
        ((b) obj).onNewTimeSignalAvailable((c) obj2);
    }
}
