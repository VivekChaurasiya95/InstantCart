package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new com.google.android.exoplayer2.offline.b(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RootTelemetryConfiguration f20720a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f20722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f20724f;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z, boolean z2, int[] iArr, int i2, int[] iArr2) {
        this.f20720a = rootTelemetryConfiguration;
        this.b = z;
        this.f20721c = z2;
        this.f20722d = iArr;
        this.f20723e = i2;
        this.f20724f = iArr2;
    }

    public final boolean A1() {
        return this.f20721c;
    }

    public final RootTelemetryConfiguration B1() {
        return this.f20720a;
    }

    public final int a() {
        return this.f20723e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.X0(parcel, 1, this.f20720a, i2, false);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20721c ? 1 : 0);
        com.facebook.internal.x.U0(parcel, 4, this.f20722d, false);
        com.facebook.internal.x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20723e);
        com.facebook.internal.x.U0(parcel, 6, this.f20724f, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public final int[] x1() {
        return this.f20722d;
    }

    public final int[] y1() {
        return this.f20724f;
    }

    public final boolean z1() {
        return this.b;
    }
}
