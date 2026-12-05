package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import defpackage.w;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
class zzgxh extends zzgxg {
    protected final byte[] zza;

    public zzgxh(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgxk) || zzd() != ((zzgxk) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzgxh)) {
            return obj.equals(this);
        }
        zzgxh zzgxhVar = (zzgxh) obj;
        int iZzr = zzr();
        int iZzr2 = zzgxhVar.zzr();
        if (iZzr == 0 || iZzr2 == 0 || iZzr == iZzr2) {
            return zzg(zzgxhVar, 0, zzd());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public byte zza(int i2) {
        return this.zza[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public byte zzb(int i2) {
        return this.zza[i2];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public void zze(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(this.zza, i2, bArr, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgxg
    public final boolean zzg(zzgxk zzgxkVar, int i2, int i3) {
        if (i3 > zzgxkVar.zzd()) {
            d.d(i3, zzd());
            return false;
        }
        int i4 = i2 + i3;
        if (i4 > zzgxkVar.zzd()) {
            int iZzd = zzgxkVar.zzd();
            StringBuilder sbU = w.u("Ran off end of other: ", ", ", i2, i3, ", ");
            sbU.append(iZzd);
            throw new IllegalArgumentException(sbU.toString());
        }
        if (!(zzgxkVar instanceof zzgxh)) {
            return zzgxkVar.zzk(i2, i4).equals(zzk(0, i3));
        }
        zzgxh zzgxhVar = (zzgxh) zzgxkVar;
        byte[] bArr = this.zza;
        byte[] bArr2 = zzgxhVar.zza;
        int iZzc = zzc() + i3;
        int iZzc2 = zzc();
        int iZzc3 = zzgxhVar.zzc() + i2;
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final int zzi(int i2, int i3, int i4) {
        return zzgzf.zzb(i2, this.zza, zzc() + i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final int zzj(int i2, int i3, int i4) {
        int iZzc = zzc() + i3;
        return zzhbu.zzf(i2, this.zza, iZzc, i4 + iZzc);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final zzgxk zzk(int i2, int i3) {
        int iZzq = zzgxk.zzq(i2, i3, zzd());
        return iZzq == 0 ? zzgxk.zzb : new zzgxe(this.zza, zzc() + i2, iZzq);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final zzgxq zzl() {
        return zzgxq.zzH(this.zza, zzc(), zzd(), true);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final String zzm(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final ByteBuffer zzn() {
        return ByteBuffer.wrap(this.zza, zzc(), zzd()).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final void zzo(zzgxb zzgxbVar) throws IOException {
        zzgxbVar.zza(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final boolean zzp() {
        int iZzc = zzc();
        return zzhbu.zzi(this.zza, iZzc, zzd() + iZzc);
    }
}
