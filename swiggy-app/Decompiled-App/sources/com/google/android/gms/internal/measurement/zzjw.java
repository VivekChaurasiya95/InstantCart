package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzjw extends zzkb {
    private final int zzc;
    private final int zzd;

    public zzjw(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzjs.zza(i2, i2 + i3, bArr.length);
        this.zzc = i2;
        this.zzd = i3;
    }

    @Override // com.google.android.gms.internal.measurement.zzkb, com.google.android.gms.internal.measurement.zzjs
    public final byte zza(int i2) {
        int iZzb = zzb();
        if (((iZzb - (i2 + 1)) | i2) >= 0) {
            return this.zzb[this.zzc + i2];
        }
        if (i2 < 0) {
            throw new ArrayIndexOutOfBoundsException(l.i(i2, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(w.g(i2, iZzb, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.measurement.zzkb, com.google.android.gms.internal.measurement.zzjs
    public final byte zzb(int i2) {
        return this.zzb[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkb, com.google.android.gms.internal.measurement.zzjs
    public final int zzb() {
        return this.zzd;
    }
}
