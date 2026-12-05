package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new zzl();
    private final Long zza;
    private final String zzb;
    private final int zzc;

    public zzk(Long l2, String str, int i2) {
        this.zza = l2;
        Objects.requireNonNull(str);
        this.zzb = str;
        this.zzc = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzk)) {
            return false;
        }
        zzk zzkVar = (zzk) obj;
        return this.zzc == zzkVar.zzc && Objects.equals(this.zza, zzkVar.zza) && Objects.equals(this.zzb, zzkVar.zzb);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, Integer.valueOf(this.zzc));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GlobalState{basicPhysicalTickerErrorRateMicrosPerSecond=");
        sb.append(this.zza);
        sb.append(", timeSignalIntentAction='");
        sb.append(this.zzb);
        sb.append(", clockErrorConfidence=");
        return l.r(sb, this.zzc, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        Long l2 = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.W0(parcel, 1, l2);
        x.Y0(parcel, 2, this.zzb, false);
        int i3 = this.zzc;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        x.f1(iE1, parcel);
    }

    public final int zza() {
        return this.zzc;
    }

    public final Long zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }
}
