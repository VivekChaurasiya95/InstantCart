package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
final class zzfvn extends zzfvp {
    public zzfvn(zzfvr zzfvrVar, CharSequence charSequence, int i2) {
        super(zzfvrVar, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.zzfvp
    public final int zzc(int i2) {
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzfvp
    public final int zzd(int i2) {
        int i3 = i2 + 4000;
        if (i3 < ((zzfvp) this).zzb.length()) {
            return i3;
        }
        return -1;
    }
}
