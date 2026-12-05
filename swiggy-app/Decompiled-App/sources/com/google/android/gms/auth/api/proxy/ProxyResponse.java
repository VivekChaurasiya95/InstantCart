package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.exoplayer2.scheduler.a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class ProxyResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new a(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20457a;
    public final PendingIntent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f20459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f20461f;

    public ProxyResponse(int i2, int i3, PendingIntent pendingIntent, int i4, Bundle bundle, byte[] bArr) {
        this.f20460e = i2;
        this.f20457a = i3;
        this.f20458c = i4;
        this.f20461f = bundle;
        this.f20459d = bArr;
        this.b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20457a);
        x.X0(parcel, 2, this.b, i2, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20458c);
        x.O0(parcel, 4, this.f20461f, false);
        x.P0(parcel, 5, this.f20459d, false);
        x.d1(parcel, 1000, 4);
        parcel.writeInt(this.f20460e);
        x.f1(iE1, parcel);
    }
}
