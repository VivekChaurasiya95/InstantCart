package com.google.android.gms.location;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.location.zzdj;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class CurrentLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = new com.google.android.gms.identity.intents.model.a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21091a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f21094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WorkSource f21097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zzd f21098i;

    public CurrentLocationRequest(long j2, int i2, int i3, long j3, boolean z, int i4, String str, WorkSource workSource, zzd zzdVar) {
        boolean z2 = true;
        if (Build.VERSION.SDK_INT >= 30 && str != null) {
            z2 = false;
        }
        c0.a(z2);
        this.f21091a = j2;
        this.b = i2;
        this.f21092c = i3;
        this.f21093d = j3;
        this.f21094e = z;
        this.f21095f = i4;
        this.f21096g = str;
        this.f21097h = workSource;
        this.f21098i = zzdVar;
    }

    public final long a() {
        return this.f21093d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CurrentLocationRequest)) {
            return false;
        }
        CurrentLocationRequest currentLocationRequest = (CurrentLocationRequest) obj;
        return this.f21091a == currentLocationRequest.f21091a && this.b == currentLocationRequest.b && this.f21092c == currentLocationRequest.f21092c && this.f21093d == currentLocationRequest.f21093d && this.f21094e == currentLocationRequest.f21094e && this.f21095f == currentLocationRequest.f21095f && com.facebook.appevents.j.t(this.f21096g, currentLocationRequest.f21096g) && com.facebook.appevents.j.t(this.f21097h, currentLocationRequest.f21097h) && com.facebook.appevents.j.t(this.f21098i, currentLocationRequest.f21098i);
    }

    public final int getPriority() {
        return this.f21092c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f21091a), Integer.valueOf(this.b), Integer.valueOf(this.f21092c), Long.valueOf(this.f21093d)});
    }

    public final String toString() {
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("CurrentLocationRequest[");
        sbY.append(g.b(this.f21092c));
        long j2 = this.f21091a;
        if (j2 != Long.MAX_VALUE) {
            sbY.append(", maxAge=");
            zzdj.zzb(j2, sbY);
        }
        long j3 = this.f21093d;
        if (j3 != Long.MAX_VALUE) {
            androidx.camera.camera2.internal.l.C(j3, ", duration=", "ms", sbY);
        }
        int i2 = this.b;
        if (i2 != 0) {
            sbY.append(", ");
            sbY.append(org.slf4j.helpers.g.p0(i2));
        }
        if (this.f21094e) {
            sbY.append(", bypass");
        }
        int i3 = this.f21095f;
        if (i3 != 0) {
            sbY.append(", ");
            sbY.append(in.swiggy.android.widgetlist.menufooter.di.a.V(i3));
        }
        String str = this.f21096g;
        if (str != null) {
            sbY.append(", moduleId=");
            sbY.append(str);
        }
        WorkSource workSource = this.f21097h;
        if (!com.google.android.gms.common.util.i.b(workSource)) {
            sbY.append(", workSource=");
            sbY.append(workSource);
        }
        zzd zzdVar = this.f21098i;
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
        parcel.writeLong(this.f21091a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21092c);
        x.d1(parcel, 4, 8);
        parcel.writeLong(this.f21093d);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f21094e ? 1 : 0);
        x.X0(parcel, 6, this.f21097h, i2, false);
        x.d1(parcel, 7, 4);
        parcel.writeInt(this.f21095f);
        x.Y0(parcel, 8, this.f21096g, false);
        x.X0(parcel, 9, this.f21098i, i2, false);
        x.f1(iE1, parcel);
    }

    public final int x1() {
        return this.b;
    }

    public final long y1() {
        return this.f21091a;
    }

    public final WorkSource z1() {
        return this.f21097h;
    }

    public final int zza() {
        return this.f21095f;
    }

    public final String zzd() {
        return this.f21096g;
    }

    public final boolean zze() {
        return this.f21094e;
    }
}
