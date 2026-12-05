package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.u1;
import com.google.android.gms.ads.internal.client.x1;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbqb extends u1 {
    private final Object zza;
    private volatile x1 zzb;

    public zzbqb() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
        this.zza = new Object();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final float zze() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final float zzf() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final float zzg() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final int zzh() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final x1 zzi() throws RemoteException {
        x1 x1Var;
        synchronized (this.zza) {
            x1Var = this.zzb;
        }
        return x1Var;
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final void zzj(boolean z) throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final void zzk() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final void zzl() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final void zzm(x1 x1Var) throws RemoteException {
        synchronized (this.zza) {
            this.zzb = x1Var;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final void zzn() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final boolean zzo() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final boolean zzp() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final boolean zzq() throws RemoteException {
        throw new RemoteException();
    }
}
