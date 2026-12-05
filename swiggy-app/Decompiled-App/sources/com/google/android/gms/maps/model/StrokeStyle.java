package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class StrokeStyle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StrokeStyle> CREATOR = new com.google.android.gms.identity.intents.model.b(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21285a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StampStyle f21288e;

    public StrokeStyle(float f2, int i2, int i3, boolean z, StampStyle stampStyle) {
        this.f21285a = f2;
        this.b = i2;
        this.f21286c = i3;
        this.f21287d = z;
        this.f21288e = stampStyle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 2, 4);
        parcel.writeFloat(this.f21285a);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f21286c);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f21287d ? 1 : 0);
        x.X0(parcel, 6, this.f21288e, i2, false);
        x.f1(iE1, parcel);
    }
}
