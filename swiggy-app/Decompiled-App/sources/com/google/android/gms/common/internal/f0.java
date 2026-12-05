package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends zzb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f20754a;
    public final int b;

    public f0(f fVar, int i2) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.f20754a = fVar;
        this.b = i2;
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) {
        int i4 = this.b;
        if (i2 == 1) {
            int i5 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) zzc.zzb(parcel, Bundle.CREATOR);
            zzc.zzf(parcel);
            c0.j(this.f20754a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f20754a.onPostInitHandler(i5, strongBinder, bundle, i4);
            this.f20754a = null;
        } else if (i2 == 2) {
            parcel.readInt();
            zzc.zzf(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i2 != 3) {
                return false;
            }
            int i6 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) zzc.zzb(parcel, zzj.CREATOR);
            zzc.zzf(parcel);
            f fVar = this.f20754a;
            c0.j(fVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            c0.i(zzjVar);
            fVar.zzc(zzjVar);
            Bundle bundle2 = zzjVar.f20816a;
            c0.j(this.f20754a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f20754a.onPostInitHandler(i6, strongBinder2, bundle2, i4);
            this.f20754a = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
