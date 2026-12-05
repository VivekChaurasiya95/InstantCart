package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes4.dex */
public class zzxq extends zzxp implements zzzh {
    public zzxq(zzxr zzxrVar) {
        super(zzxrVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzxp
    public final void zzH() {
        super.zzH();
        if (((zzxr) this.zza).zza != zzxk.zze()) {
            zzxr zzxrVar = (zzxr) this.zza;
            zzxrVar.zza = zzxrVar.zza.clone();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzxp, com.google.android.gms.internal.gtm.zzzf
    /* JADX INFO: renamed from: zzJ, reason: merged with bridge method [inline-methods] */
    public final zzxr zzE() {
        boolean zZzaq = ((zzxr) this.zza).zzaq();
        zzxv zzxvVar = this.zza;
        if (!zZzaq) {
            return (zzxr) zzxvVar;
        }
        ((zzxr) zzxvVar).zza.zzi();
        return (zzxr) super.zzE();
    }
}
