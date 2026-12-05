package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzg> CREATOR;
    private final long zza;
    private final int zzb;

    static {
        new zzg(0L, 0);
        CREATOR = new zzh();
    }

    public zzg(long j2, int i2) {
        if (i2 < 0 || i2 > 999999999) {
            throw new com.google.android.gms.time.zza("Nano adjustment should be in the range 0 to 999,999,999");
        }
        this.zza = j2;
        this.zzb = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzg)) {
            return false;
        }
        zzg zzgVar = (zzg) obj;
        return this.zza == zzgVar.zza && this.zzb == zzgVar.zzb;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Integer.valueOf(this.zzb));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParcelableDuration{seconds=");
        sb.append(this.zza);
        sb.append(", nano=");
        return l.r(sb, this.zzb, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        long j2 = this.zza;
        x.d1(parcel, 1, 8);
        parcel.writeLong(j2);
        int i3 = this.zzb;
        x.d1(parcel, 2, 4);
        parcel.writeInt(i3);
        x.f1(iE1, parcel);
    }

    public final int zza() {
        return this.zzb;
    }

    public final long zzb() {
        return this.zza;
    }

    public final long zzc() {
        return zzbz.zza(zzbz.zzb(this.zza, 1000L), this.zzb / 1000000);
    }

    public final boolean zzd() {
        return this.zza < 0;
    }

    public final boolean zze() {
        return this.zza == 0 && this.zzb == 0;
    }
}
