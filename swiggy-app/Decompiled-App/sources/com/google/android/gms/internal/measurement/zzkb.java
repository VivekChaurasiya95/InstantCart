package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.gson.internal.c;
import defpackage.w;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class zzkb extends zzjz {
    protected final byte[] zzb;

    public zzkb(byte[] bArr) {
        super();
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjs) || zzb() != ((zzjs) obj).zzb()) {
            return false;
        }
        if (zzb() == 0) {
            return true;
        }
        if (!(obj instanceof zzkb)) {
            return obj.equals(this);
        }
        zzkb zzkbVar = (zzkb) obj;
        int iZza = zza();
        int iZza2 = zzkbVar.zza();
        if (iZza == 0 || iZza2 == 0 || iZza == iZza2) {
            return zza(zzkbVar, 0, zzb());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final boolean zza(zzjs zzjsVar, int i2, int i3) {
        if (i3 > zzjsVar.zzb()) {
            d.d(i3, zzb());
            return false;
        }
        if (i3 > zzjsVar.zzb()) {
            c.t(w.g(i3, zzjsVar.zzb(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (!(zzjsVar instanceof zzkb)) {
            return zzjsVar.zza(0, i3).equals(zza(0, i3));
        }
        zzkb zzkbVar = (zzkb) zzjsVar;
        byte[] bArr = this.zzb;
        byte[] bArr2 = zzkbVar.zzb;
        int iZzc = zzc() + i3;
        int iZzc2 = zzc();
        int iZzc3 = zzkbVar.zzc();
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final int zzb(int i2, int i3, int i4) {
        return zzle.zza(i2, this.zzb, zzc(), i4);
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public byte zzb(int i2) {
        return this.zzb[i2];
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final zzjs zza(int i2, int i3) {
        int iZza = zzjs.zza(0, i3, zzb());
        if (iZza == 0) {
            return zzjs.zza;
        }
        return new zzjw(this.zzb, zzc(), iZza);
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final void zza(zzjp zzjpVar) throws IOException {
        zzjpVar.zza(this.zzb, zzc(), zzb());
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public byte zza(int i2) {
        return this.zzb[i2];
    }
}
