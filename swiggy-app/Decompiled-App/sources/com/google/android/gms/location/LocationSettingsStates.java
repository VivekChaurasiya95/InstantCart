package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new com.google.android.gms.identity.intents.model.a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21127a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f21130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21131f;

    public LocationSettingsStates(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f21127a = z;
        this.b = z2;
        this.f21128c = z3;
        this.f21129d = z4;
        this.f21130e = z5;
        this.f21131f = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21127a ? 1 : 0);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21128c ? 1 : 0);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f21129d ? 1 : 0);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f21130e ? 1 : 0);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f21131f ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
