package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.gson.internal.c;
import defpackage.w;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new zzp();
    private final int zza;
    private final long zzb;

    public zzo(int i2, long j2) {
        if (i2 != 1) {
            c.t("Invalid ticker type. Refer to @TickerType to see all the valid cases.");
            throw null;
        }
        this.zza = 1;
        this.zzb = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzo)) {
            return false;
        }
        zzo zzoVar = (zzo) obj;
        return this.zza == zzoVar.zza && this.zzb == zzoVar.zzb;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.zza), Long.valueOf(this.zzb));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParcelableTicks{tickerType=");
        sb.append(this.zza);
        sb.append(", value=");
        return w.i(this.zzb, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.zza;
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        long j2 = this.zzb;
        x.d1(parcel, 2, 8);
        parcel.writeLong(j2);
        x.f1(iE1, parcel);
    }

    public final int zza() {
        return this.zza;
    }

    public final long zzb() {
        return this.zzb;
    }
}
