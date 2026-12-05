package com.google.android.gms.internal.gtm;

import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.gson.internal.c;
import defpackage.w;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
class zzua extends zztz {
    protected final byte[] zza;

    public zzua(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzud) || zzd() != ((zzud) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzua)) {
            return obj.equals(this);
        }
        zzua zzuaVar = (zzua) obj;
        int iZzk = zzk();
        int iZzk2 = zzuaVar.zzk();
        if (iZzk != 0 && iZzk2 != 0 && iZzk != iZzk2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > zzuaVar.zzd()) {
            d.d(iZzd, zzd());
            return false;
        }
        if (iZzd > zzuaVar.zzd()) {
            c.t(w.g(iZzd, zzuaVar.zzd(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzuaVar.zza;
        zzuaVar.zzc();
        int i2 = 0;
        int i3 = 0;
        while (i2 < iZzd) {
            if (bArr[i2] != bArr2[i3]) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public byte zza(int i2) {
        return this.zza[i2];
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public byte zzb(int i2) {
        return this.zza[i2];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public final int zze(int i2, int i3, int i4) {
        return zzye.zzb(i2, this.zza, 0, i4);
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public final zzud zzf(int i2, int i3) {
        int iZzj = zzud.zzj(0, i3, zzd());
        return iZzj == 0 ? zzud.zzb : new zztx(this.zza, 0, iZzj);
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public final String zzg(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public final void zzh(zztt zzttVar) throws IOException {
        zzttVar.zza(this.zza, 0, zzd());
    }

    @Override // com.google.android.gms.internal.gtm.zzud
    public final boolean zzi() {
        return zzaaz.zzf(this.zza, 0, zzd());
    }
}
