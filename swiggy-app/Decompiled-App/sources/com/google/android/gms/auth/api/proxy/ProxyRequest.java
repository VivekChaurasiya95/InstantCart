package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.compose.ui.unit.a;
import com.facebook.internal.x;
import com.google.android.exoplayer2.offline.b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class ProxyRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyRequest> CREATOR = new b(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20452a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f20454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f20456f;

    public ProxyRequest(int i2, String str, int i3, long j2, byte[] bArr, Bundle bundle) {
        this.f20455e = i2;
        this.f20452a = str;
        this.b = i3;
        this.f20453c = j2;
        this.f20454d = bArr;
        this.f20456f = bundle;
    }

    public final String toString() {
        return a.j(this.b, "ProxyRequest[ url: ", this.f20452a, ", method: ", " ]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20452a, false);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 8);
        parcel.writeLong(this.f20453c);
        x.P0(parcel, 4, this.f20454d, false);
        x.O0(parcel, 5, this.f20456f, false);
        x.d1(parcel, 1000, 4);
        parcel.writeInt(this.f20455e);
        x.f1(iE1, parcel);
    }
}
