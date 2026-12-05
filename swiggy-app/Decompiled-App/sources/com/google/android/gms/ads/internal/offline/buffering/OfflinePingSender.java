package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import com.google.android.gms.ads.internal.client.e;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbte;

/* JADX INFO: loaded from: classes4.dex */
public class OfflinePingSender extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzbte f20209e;

    public OfflinePingSender(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        r rVar = u.f20132e.b;
        zzbph zzbphVar = new zzbph();
        rVar.getClass();
        this.f20209e = (zzbte) new e(context, zzbphVar).d(context, false);
    }

    @Override // androidx.work.Worker
    @NonNull
    public final p doWork() {
        try {
            this.f20209e.zzh();
            return p.b();
        } catch (RemoteException unused) {
            return new m();
        }
    }
}
