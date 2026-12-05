package com.google.android.gms.internal.location;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.i;
import com.google.android.gms.location.LocationRequest;
import java.util.Iterator;
import java.util.List;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zzdd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdd> CREATOR = new zzde();
    LocationRequest zza;

    public zzdd(LocationRequest locationRequest, List list, boolean z, boolean z2, String str, boolean z3, boolean z4, String str2, long j2) {
        int i2;
        int i3;
        int i4 = locationRequest.f21111a;
        long j3 = locationRequest.b;
        long jMin = locationRequest.f21112c;
        long j4 = locationRequest.f21113d;
        long j5 = locationRequest.f21114e;
        int i5 = locationRequest.f21115f;
        float f2 = locationRequest.f21116g;
        boolean z5 = locationRequest.f21117h;
        long j6 = locationRequest.f21118i;
        int i6 = locationRequest.f21119j;
        boolean z6 = z5;
        int i7 = locationRequest.f21120k;
        String str3 = locationRequest.f21121l;
        boolean z7 = locationRequest.f21122m;
        WorkSource workSource = locationRequest.n;
        zzd zzdVar = locationRequest.o;
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzd zzdVar2 = zzdVar;
                    ClientIdentity clientIdentity = (ClientIdentity) it.next();
                    i.a(workSource, clientIdentity.f20719a, clientIdentity.b);
                    i6 = i6;
                    zzdVar = zzdVar2;
                }
            }
        }
        zzd zzdVar3 = zzdVar;
        int i8 = i6;
        if (z) {
            g.o0(1);
            i2 = 1;
        } else {
            i2 = i8;
        }
        i7 = z2 ? 2 : i7;
        if (str != null) {
            i3 = i2;
            if (Build.VERSION.SDK_INT < 30) {
                str3 = str;
            }
        } else {
            i3 = i2;
            if (str2 != null && Build.VERSION.SDK_INT < 30) {
                str3 = str2;
            }
        }
        boolean z8 = z3 ? true : z7;
        z6 = z4 ? true : z6;
        if (j2 != Long.MAX_VALUE) {
            c0.b(j2 == -1 || j2 >= 0, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            j6 = j2;
        }
        if (jMin == -1) {
            jMin = j3;
        } else if (i4 != 105) {
            jMin = Math.min(jMin, j3);
        }
        this.zza = new LocationRequest(i4, j3, jMin, Math.max(j4, j3), Long.MAX_VALUE, j5, i5, f2, z6, j6 == -1 ? j3 : j6, i3, i7, str3, z8, new WorkSource(workSource), zzdVar3);
    }

    @Deprecated
    public static zzdd zza(String str, LocationRequest locationRequest) {
        return new zzdd(locationRequest, null, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzdd) {
            return j.t(this.zza, ((zzdd) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.zza, i2, false);
        x.f1(iE1, parcel);
    }
}
