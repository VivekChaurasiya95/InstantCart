package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new com.google.android.exoplayer2.offline.b(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20496a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f20497c;

    public GoogleSignInOptionsExtensionParcelable(int i2, int i3, Bundle bundle) {
        this.f20496a = i2;
        this.b = i3;
        this.f20497c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20496a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.O0(parcel, 3, this.f20497c, false);
        x.f1(iE1, parcel);
    }
}
