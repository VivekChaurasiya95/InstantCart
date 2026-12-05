package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20757a;
    public final /* synthetic */ f b;

    public g0(f fVar, int i2) {
        this.b = fVar;
        this.f20757a = i2;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        f fVar = this.b;
        if (iBinder == null) {
            fVar.zzf(16);
            return;
        }
        synchronized (fVar.zzh()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                fVar.zzi((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof o)) ? new y(iBinder) : (o) iInterfaceQueryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.zzb(0, null, this.f20757a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        f fVar = this.b;
        synchronized (fVar.zzh()) {
            fVar.zzi(null);
        }
        f fVar2 = this.b;
        int i2 = this.f20757a;
        Handler handler = fVar2.zzb;
        handler.sendMessage(handler.obtainMessage(6, i2, 1));
    }
}
