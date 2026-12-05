package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzfvp extends zzfuh {
    final CharSequence zzb;
    int zzc = 0;
    int zzd = Integer.MAX_VALUE;

    public zzfvp(zzfvr zzfvrVar, CharSequence charSequence) {
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.zzfuh
    public final /* bridge */ /* synthetic */ Object zza() {
        int iZzc;
        int i2 = this.zzc;
        while (true) {
            int i3 = this.zzc;
            if (i3 == -1) {
                zzb();
                return null;
            }
            int iZzd = zzd(i3);
            if (iZzd == -1) {
                iZzd = this.zzb.length();
                this.zzc = -1;
                iZzc = -1;
            } else {
                iZzc = zzc(iZzd);
                this.zzc = iZzc;
            }
            if (iZzc != i2) {
                if (i2 < iZzd) {
                    this.zzb.charAt(i2);
                }
                if (i2 < iZzd) {
                    this.zzb.charAt(iZzd - 1);
                }
                int i4 = this.zzd;
                if (i4 == 1) {
                    CharSequence charSequence = this.zzb;
                    int length = charSequence.length();
                    this.zzc = -1;
                    if (length > i2) {
                        charSequence.charAt(length - 1);
                    }
                    iZzd = length;
                } else {
                    this.zzd = i4 - 1;
                }
                return this.zzb.subSequence(i2, iZzd).toString();
            }
            int i5 = iZzc + 1;
            this.zzc = i5;
            if (i5 > this.zzb.length()) {
                this.zzc = -1;
            }
        }
    }

    public abstract int zzc(int i2);

    public abstract int zzd(int i2);
}
