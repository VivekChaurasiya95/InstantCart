package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
final class zzbo implements s, zzcs {
    final /* synthetic */ zzbp zza;
    private final zzbn zzb;
    private o zzc;
    private boolean zzd = true;

    public zzbo(zzbp zzbpVar, o oVar, zzbn zzbnVar) {
        this.zza = zzbpVar;
        this.zzc = oVar;
        this.zzb = zzbnVar;
    }

    @Override // com.google.android.gms.common.api.internal.s
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        m mVarB;
        boolean z;
        zzda zzdaVar = (zzda) obj;
        i iVar = (i) obj2;
        synchronized (this) {
            mVarB = this.zzc.b();
            z = this.zzd;
            this.zzc.a();
        }
        if (mVarB == null) {
            iVar.b(Boolean.FALSE);
        } else {
            this.zzb.zza(zzdaVar, mVarB, z, iVar);
        }
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized o zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzb() {
        m mVarB;
        synchronized (this) {
            this.zzd = false;
            mVarB = this.zzc.b();
        }
        if (mVarB != null) {
            this.zza.doUnregisterEventListener(mVarB, 2441);
        }
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized void zzc(o oVar) {
        o oVar2 = this.zzc;
        if (oVar2 != oVar) {
            oVar2.a();
            this.zzc = oVar;
        }
    }
}
