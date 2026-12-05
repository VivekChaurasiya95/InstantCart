package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.gson.internal.c;
import defpackage.w;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new zzn();
    private final zzg zza;
    private final zzg zzb;
    private final zzg zzc;
    private final zzg zzd;

    public zzm(zzg zzgVar, zzg zzgVar2, zzg zzgVar3, zzg zzgVar4) {
        if (zzgVar3.zze()) {
            c.t("deltaClock == 0");
            throw null;
        }
        if (zzgVar4.zzd()) {
            c.t("deltaClockError must not be negative");
            throw null;
        }
        Objects.requireNonNull(zzgVar);
        this.zza = zzgVar;
        Objects.requireNonNull(zzgVar2);
        this.zzb = zzgVar2;
        this.zzc = zzgVar3;
        this.zzd = zzgVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzm.class == obj.getClass()) {
            zzm zzmVar = (zzm) obj;
            if (this.zza.equals(zzmVar.zza) && this.zzb.equals(zzmVar.zzb) && this.zzc.equals(zzmVar.zzc) && this.zzd.equals(zzmVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        zzg zzgVar = this.zzd;
        zzg zzgVar2 = this.zzc;
        zzg zzgVar3 = this.zzb;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(zzgVar3);
        return l.w(w.w("ParcelableClockAdjustmentPeriod{beginRelativePhysical=", strValueOf, ", durationPhysical=", strValueOf2, ", deltaClock="), String.valueOf(zzgVar2), ", deltaClockError=", String.valueOf(zzgVar), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.zza, i2, false);
        x.X0(parcel, 2, this.zzb, i2, false);
        x.X0(parcel, 3, this.zzc, i2, false);
        x.X0(parcel, 4, this.zzd, i2, false);
        x.f1(iE1, parcel);
    }

    public final zzg zza() {
        return this.zza;
    }

    public final zzg zzb() {
        return this.zzc;
    }

    public final zzg zzc() {
        return this.zzd;
    }

    public final zzg zzd() {
        return this.zzb;
    }
}
