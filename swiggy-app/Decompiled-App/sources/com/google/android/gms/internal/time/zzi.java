package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR;
    private final long zza;
    private final int zzb;

    static {
        new zzi(0L, 0);
        new zzi(31556889864403199L, 999999999);
        new zzi(-31557014167219200L, 0);
        CREATOR = new zzj();
    }

    public zzi(long j2, int i2) {
        if (j2 < -31557014167219200L || j2 > 31556889864403199L) {
            throw new com.google.android.gms.time.zza("Instant exceeds minimum or maximum instant");
        }
        this.zza = j2;
        if (i2 < 0 || i2 > 999999999) {
            throw new com.google.android.gms.time.zza("Nano adjustment should be in the range 0 to 999,999,999");
        }
        this.zzb = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzi)) {
            return false;
        }
        zzi zziVar = (zzi) obj;
        return this.zza == zziVar.zza && this.zzb == zziVar.zzb;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Integer.valueOf(this.zzb));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParcelableInstant{epochSecond=");
        sb.append(this.zza);
        sb.append(", nanosOfSecond=");
        return l.r(sb, this.zzb, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        long j2 = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 8);
        parcel.writeLong(j2);
        int i3 = this.zzb;
        x.d1(parcel, 2, 4);
        parcel.writeInt(i3);
        x.f1(iE1, parcel);
    }

    public final long zza() {
        long j2 = this.zza;
        int i2 = this.zzb / 1000000;
        if (j2 < 0 && i2 > 0) {
            j2++;
            i2 += HarvestErrorCodes.NSURLErrorBadURL;
        }
        return zzbz.zzb(j2, 1000L) + ((long) i2);
    }
}
