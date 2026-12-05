package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new zzq();
    private final String zza;
    private final String zzb;
    private final int zzc;
    private final int zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final String zzh;

    public zzp(String str, String str2, int i2, int i3, int i4, int i5, int i6, String str3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = i5;
        this.zzg = i6;
        this.zzh = str3;
    }

    public static zzp zzf(String str, String str2, int i2, int i3, int i4, int i5, int i6, String str3) {
        return new zzp(str, str2, i2, i3, i4, i5, i6, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzp)) {
            return false;
        }
        zzp zzpVar = (zzp) obj;
        return this.zzc == zzpVar.zzc && this.zzd == zzpVar.zzd && Objects.equals(this.zza, zzpVar.zza) && this.zze == zzpVar.zze && this.zzf == zzpVar.zzf;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), Integer.valueOf(this.zze), Integer.valueOf(this.zzf));
    }

    @NonNull
    public final String toString() {
        zzis zzisVarZza = zziu.zza(this);
        zzisVarZza.zzb("name", this.zza);
        zzisVarZza.zzb("modelName", this.zzb);
        zzisVarZza.zza("type", this.zzc);
        zzisVarZza.zza("variant", this.zzd);
        zzisVarZza.zza("id", this.zze);
        zzisVarZza.zza(LoggingConstants.VERSION_KEY, this.zzf);
        return zzisVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        String str = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, str, false);
        x.Y0(parcel, 2, this.zzb, false);
        int i3 = this.zzc;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.zzd;
        x.d1(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.zze;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.zzf;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.zzg;
        x.d1(parcel, 7, 4);
        parcel.writeInt(i7);
        x.Y0(parcel, 8, this.zzh, false);
        x.f1(iE1, parcel);
    }

    public final int zza() {
        return this.zzg;
    }

    public final int zzb() {
        return this.zze;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return this.zzd;
    }

    public final int zze() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zzh;
    }

    public final String zzh() {
        return this.zzb;
    }

    public final String zzi() {
        return this.zza;
    }
}
