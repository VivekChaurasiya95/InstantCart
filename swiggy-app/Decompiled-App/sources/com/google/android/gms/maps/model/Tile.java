package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class Tile extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Tile> CREATOR = new com.google.android.gms.identity.intents.model.b(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21290a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f21291c;

    public Tile(int i2, byte[] bArr, int i3) {
        this.f21290a = i2;
        this.b = i3;
        this.f21291c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.f21290a);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.b);
        x.P0(parcel, 4, this.f21291c, false);
        x.f1(iE1, parcel);
    }
}
