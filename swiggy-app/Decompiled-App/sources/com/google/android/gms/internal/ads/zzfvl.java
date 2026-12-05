package com.google.android.gms.internal.ads;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes4.dex */
final class zzfvl extends zzfvp {
    final /* synthetic */ zzfun zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfvl(zzfvr zzfvrVar, CharSequence charSequence, zzfun zzfunVar) {
        super(zzfvrVar, charSequence);
        this.zza = zzfunVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfvp
    public final int zzc(int i2) {
        return i2 + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfvp
    public final int zzd(int i2) {
        CharSequence charSequence = ((zzfvp) this).zzb;
        int length = charSequence.length();
        zzfvc.zzb(i2, length, FirebaseAnalytics.Param.INDEX);
        while (i2 < length) {
            if (this.zza.zzb(charSequence.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }
}
