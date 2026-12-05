package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.location.zzdj;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = new com.google.android.gms.identity.intents.model.b(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21103a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzd f21106e;

    public LastLocationRequest(long j2, int i2, boolean z, String str, zzd zzdVar) {
        this.f21103a = j2;
        this.b = i2;
        this.f21104c = z;
        this.f21105d = str;
        this.f21106e = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        return this.f21103a == lastLocationRequest.f21103a && this.b == lastLocationRequest.b && this.f21104c == lastLocationRequest.f21104c && com.facebook.appevents.j.t(this.f21105d, lastLocationRequest.f21105d) && com.facebook.appevents.j.t(this.f21106e, lastLocationRequest.f21106e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f21103a), Integer.valueOf(this.b), Boolean.valueOf(this.f21104c)});
    }

    public final String toString() {
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("LastLocationRequest[");
        long j2 = this.f21103a;
        if (j2 != Long.MAX_VALUE) {
            sbY.append("maxAge=");
            zzdj.zzb(j2, sbY);
        }
        int i2 = this.b;
        if (i2 != 0) {
            sbY.append(", ");
            sbY.append(org.slf4j.helpers.g.p0(i2));
        }
        if (this.f21104c) {
            sbY.append(", bypass");
        }
        String str = this.f21105d;
        if (str != null) {
            sbY.append(", moduleId=");
            sbY.append(str);
        }
        zzd zzdVar = this.f21106e;
        if (zzdVar != null) {
            sbY.append(", impersonation=");
            sbY.append(zzdVar);
        }
        sbY.append(']');
        return sbY.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 8);
        parcel.writeLong(this.f21103a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21104c ? 1 : 0);
        x.Y0(parcel, 4, this.f21105d, false);
        x.X0(parcel, 5, this.f21106e, i2, false);
        x.f1(iE1, parcel);
    }
}
