package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import androidx.databinding.o;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.location.zzdj;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new o(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21111a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f21116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f21118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f21119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f21120k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f21121l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f21122m;
    public final WorkSource n;
    public final zzd o;

    public LocationRequest(int i2, long j2, long j3, long j4, long j5, long j6, int i3, float f2, boolean z, long j7, int i4, int i5, String str, boolean z2, WorkSource workSource, zzd zzdVar) {
        this.f21111a = i2;
        this.b = j2;
        this.f21112c = j3;
        this.f21113d = j4;
        this.f21114e = j5 == Long.MAX_VALUE ? j6 : Math.min(Math.max(1L, j5 - SystemClock.elapsedRealtime()), j6);
        this.f21115f = i3;
        this.f21116g = f2;
        this.f21117h = z;
        this.f21118i = j7 != -1 ? j7 : j2;
        this.f21119j = i4;
        this.f21120k = i5;
        this.f21121l = str;
        this.f21122m = z2;
        this.n = workSource;
        this.o = zzdVar;
    }

    public static LocationRequest a() {
        return new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        int i2 = this.f21111a;
        if (i2 != locationRequest.f21111a) {
            return false;
        }
        if ((i2 == 105 || this.b == locationRequest.b) && this.f21112c == locationRequest.f21112c && x1() == locationRequest.x1()) {
            return (!x1() || this.f21113d == locationRequest.f21113d) && this.f21114e == locationRequest.f21114e && this.f21115f == locationRequest.f21115f && this.f21116g == locationRequest.f21116g && this.f21117h == locationRequest.f21117h && this.f21119j == locationRequest.f21119j && this.f21120k == locationRequest.f21120k && this.f21122m == locationRequest.f21122m && this.n.equals(locationRequest.n) && com.facebook.appevents.j.t(this.f21121l, locationRequest.f21121l) && com.facebook.appevents.j.t(this.o, locationRequest.o);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21111a), Long.valueOf(this.b), Long.valueOf(this.f21112c), this.n});
    }

    public final String toString() {
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("Request[");
        int i2 = this.f21111a;
        if (i2 == 105) {
            sbY.append(g.b(i2));
        } else {
            sbY.append("@");
            boolean zX1 = x1();
            long j2 = this.b;
            if (zX1) {
                zzdj.zzb(j2, sbY);
                sbY.append(RemoteSettings.FORWARD_SLASH_STRING);
                zzdj.zzb(this.f21113d, sbY);
            } else {
                zzdj.zzb(j2, sbY);
            }
            sbY.append(" ");
            sbY.append(g.b(this.f21111a));
        }
        if (this.f21111a == 105 || this.f21112c != this.b) {
            sbY.append(", minUpdateInterval=");
            long j3 = this.f21112c;
            sbY.append(j3 == Long.MAX_VALUE ? "∞" : zzdj.zza(j3));
        }
        float f2 = this.f21116g;
        if (f2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            sbY.append(", minUpdateDistance=");
            sbY.append(f2);
        }
        boolean z = this.f21111a == 105;
        long j4 = this.f21118i;
        if (!z ? j4 != this.b : j4 != Long.MAX_VALUE) {
            sbY.append(", maxUpdateAge=");
            long j5 = this.f21118i;
            sbY.append(j5 != Long.MAX_VALUE ? zzdj.zza(j5) : "∞");
        }
        long j6 = this.f21114e;
        if (j6 != Long.MAX_VALUE) {
            sbY.append(", duration=");
            zzdj.zzb(j6, sbY);
        }
        if (this.f21115f != Integer.MAX_VALUE) {
            sbY.append(", maxUpdates=");
            sbY.append(this.f21115f);
        }
        int i3 = this.f21120k;
        if (i3 != 0) {
            sbY.append(", ");
            sbY.append(in.swiggy.android.widgetlist.menufooter.di.a.V(i3));
        }
        int i4 = this.f21119j;
        if (i4 != 0) {
            sbY.append(", ");
            sbY.append(org.slf4j.helpers.g.p0(i4));
        }
        if (this.f21117h) {
            sbY.append(", waitForAccurateLocation");
        }
        if (this.f21122m) {
            sbY.append(", bypass");
        }
        String str = this.f21121l;
        if (str != null) {
            sbY.append(", moduleId=");
            sbY.append(str);
        }
        WorkSource workSource = this.n;
        if (!com.google.android.gms.common.util.i.b(workSource)) {
            sbY.append(", ");
            sbY.append(workSource);
        }
        zzd zzdVar = this.o;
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
        int i3 = this.f21111a;
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        long j2 = this.b;
        x.d1(parcel, 2, 8);
        parcel.writeLong(j2);
        long j3 = this.f21112c;
        x.d1(parcel, 3, 8);
        parcel.writeLong(j3);
        int i4 = this.f21115f;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i4);
        x.d1(parcel, 7, 4);
        parcel.writeFloat(this.f21116g);
        long j4 = this.f21113d;
        x.d1(parcel, 8, 8);
        parcel.writeLong(j4);
        x.d1(parcel, 9, 4);
        parcel.writeInt(this.f21117h ? 1 : 0);
        x.d1(parcel, 10, 8);
        parcel.writeLong(this.f21114e);
        long j5 = this.f21118i;
        x.d1(parcel, 11, 8);
        parcel.writeLong(j5);
        x.d1(parcel, 12, 4);
        parcel.writeInt(this.f21119j);
        x.d1(parcel, 13, 4);
        parcel.writeInt(this.f21120k);
        x.Y0(parcel, 14, this.f21121l, false);
        x.d1(parcel, 15, 4);
        parcel.writeInt(this.f21122m ? 1 : 0);
        x.X0(parcel, 16, this.n, i2, false);
        x.X0(parcel, 17, this.o, i2, false);
        x.f1(iE1, parcel);
    }

    public final boolean x1() {
        long j2 = this.f21113d;
        return j2 > 0 && (j2 >> 1) >= this.b;
    }

    public final void y1(long j2) {
        c0.b(j2 >= 0, "intervalMillis must be greater than or equal to 0");
        long j3 = this.f21112c;
        long j4 = this.b;
        if (j3 == j4 / 6) {
            this.f21112c = j2 / 6;
        }
        if (this.f21118i == j4) {
            this.f21118i = j2;
        }
        this.b = j2;
    }
}
