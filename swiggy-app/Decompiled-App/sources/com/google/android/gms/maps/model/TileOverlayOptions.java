package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.maps.zzaz;

/* JADX INFO: loaded from: classes4.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new com.google.android.gms.identity.intents.model.a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzaz f21292a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f21295e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        zzaz zzazVar = this.f21292a;
        x.T0(parcel, 2, zzazVar == null ? null : zzazVar.asBinder());
        boolean z = this.b;
        x.d1(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        float f2 = this.f21293c;
        x.d1(parcel, 4, 4);
        parcel.writeFloat(f2);
        boolean z2 = this.f21294d;
        x.d1(parcel, 5, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f3 = this.f21295e;
        x.d1(parcel, 6, 4);
        parcel.writeFloat(f3);
        x.f1(iE1, parcel);
    }
}
