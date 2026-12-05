package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;

/* JADX INFO: loaded from: classes4.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new com.google.android.gms.identity.intents.model.a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21786a;
    public final ConnectionResult b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zav f21787c;

    public zak(int i2, ConnectionResult connectionResult, zav zavVar) {
        this.f21786a = i2;
        this.b = connectionResult;
        this.f21787c = zavVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21786a);
        x.X0(parcel, 2, this.b, i2, false);
        x.X0(parcel, 3, this.f21787c, i2, false);
        x.f1(iE1, parcel);
    }
}
