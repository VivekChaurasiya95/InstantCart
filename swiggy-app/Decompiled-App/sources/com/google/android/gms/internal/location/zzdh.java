package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.compose.a;
import com.facebook.appevents.h;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzdh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdh> CREATOR = new zzdi();
    private final String zza;
    private final long zzb;
    private final short zzc;
    private final double zzd;
    private final double zze;
    private final float zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;

    public zzdh(String str, int i2, short s, double d2, double d3, float f2, long j2, int i3, int i4) {
        if (str == null || str.length() > 100) {
            c.t("requestId is null or too long: ".concat(String.valueOf(str)));
            throw null;
        }
        if (f2 <= b.DEFAULT_ASPECT_RATIO) {
            c.t(a.j(f2, "invalid radius: "));
            throw null;
        }
        if (d2 > 90.0d || d2 < -90.0d) {
            h.i("invalid latitude: ", d2);
            throw null;
        }
        if (d3 > 180.0d || d3 < -180.0d) {
            h.i("invalid longitude: ", d3);
            throw null;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            c.t(l.i(i2, "No supported transition specified: "));
            throw null;
        }
        this.zzc = s;
        this.zza = str;
        this.zzd = d2;
        this.zze = d3;
        this.zzf = f2;
        this.zzb = j2;
        this.zzg = i5;
        this.zzh = i3;
        this.zzi = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzdh) {
            zzdh zzdhVar = (zzdh) obj;
            if (this.zzf == zzdhVar.zzf && this.zzd == zzdhVar.zzd && this.zze == zzdhVar.zze && this.zzc == zzdhVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final long getExpirationTime() {
        return this.zzb;
    }

    public final double getLatitude() {
        return this.zzd;
    }

    public final int getLoiteringDelay() {
        return this.zzi;
    }

    public final double getLongitude() {
        return this.zze;
    }

    public final int getNotificationResponsiveness() {
        return this.zzh;
    }

    public final float getRadius() {
        return this.zzf;
    }

    public final String getRequestId() {
        return this.zza;
    }

    public final int getTransitionTypes() {
        return this.zzg;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.zzd);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.zze);
        return ((((Float.floatToIntBits(this.zzf) + ((((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31)) * 31) + this.zzc) * 31) + this.zzg;
    }

    public final String toString() {
        String str;
        Locale locale = Locale.US;
        short s = this.zzc;
        if (s != -1) {
            str = s != 1 ? "UNKNOWN" : "CIRCLE";
        } else {
            str = "INVALID";
        }
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", str, this.zza.replaceAll("\\p{C}", "?"), Integer.valueOf(this.zzg), Double.valueOf(this.zzd), Double.valueOf(this.zze), Float.valueOf(this.zzf), Integer.valueOf(this.zzh / 1000), Integer.valueOf(this.zzi), Long.valueOf(this.zzb));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.zza, false);
        long j2 = this.zzb;
        x.d1(parcel, 2, 8);
        parcel.writeLong(j2);
        short s = this.zzc;
        x.d1(parcel, 3, 4);
        parcel.writeInt(s);
        double d2 = this.zzd;
        x.d1(parcel, 4, 8);
        parcel.writeDouble(d2);
        double d3 = this.zze;
        x.d1(parcel, 5, 8);
        parcel.writeDouble(d3);
        float f2 = this.zzf;
        x.d1(parcel, 6, 4);
        parcel.writeFloat(f2);
        int i3 = this.zzg;
        x.d1(parcel, 7, 4);
        parcel.writeInt(i3);
        int i4 = this.zzh;
        x.d1(parcel, 8, 4);
        parcel.writeInt(i4);
        int i5 = this.zzi;
        x.d1(parcel, 9, 4);
        parcel.writeInt(i5);
        x.f1(iE1, parcel);
    }
}
