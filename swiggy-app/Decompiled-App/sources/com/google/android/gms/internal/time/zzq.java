package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new zzr();
    private final zzg zza;
    private final zzi zzb;
    private final zzo zzc;
    private final List zzd;
    private final List zze;

    public zzq(zzg zzgVar, zzi zziVar, zzo zzoVar, List list, List list2) {
        Objects.requireNonNull(zzgVar);
        this.zza = zzgVar;
        Objects.requireNonNull(zziVar);
        this.zzb = zziVar;
        Objects.requireNonNull(zzoVar);
        this.zzc = zzoVar;
        Objects.requireNonNull(list);
        this.zzd = list;
        Objects.requireNonNull(list2);
        this.zze = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.zza.equals(zzqVar.zza) && this.zzb.equals(zzqVar.zzb) && this.zzc.equals(zzqVar.zzc) && this.zzd.equals(zzqVar.zzd) && this.zze.equals(zzqVar.zze);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        List list = this.zze;
        List list2 = this.zzd;
        zzo zzoVar = this.zzc;
        zzi zziVar = this.zzb;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(zziVar);
        String strValueOf3 = String.valueOf(zzoVar);
        String strValueOf4 = String.valueOf(list2);
        String strValueOf5 = String.valueOf(list);
        StringBuilder sbW = w.w("TimeSignalResult{estimatedError=", strValueOf, ", currentTime=", strValueOf2, ", acquisitionTicks=");
        a.z(sbW, strValueOf3, ", pastUnixEpochClockAdjustments=", strValueOf4, ", futureUnixEpochClockAdjustments=");
        return l.v(sbW, strValueOf5, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.zza, i2, false);
        x.X0(parcel, 2, this.zzb, i2, false);
        x.X0(parcel, 3, this.zzc, i2, false);
        x.c1(parcel, 4, this.zzd, false);
        x.c1(parcel, 5, this.zze, false);
        x.f1(iE1, parcel);
    }

    public final zzg zza() {
        return this.zza;
    }

    public final zzi zzb() {
        return this.zzb;
    }

    public final zzo zzc() {
        return this.zzc;
    }

    public final List zzd() {
        return this.zze;
    }

    public final List zze() {
        return this.zzd;
    }
}
