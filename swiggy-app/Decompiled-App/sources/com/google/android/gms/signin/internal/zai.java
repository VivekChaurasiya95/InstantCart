package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zat;

/* JADX INFO: loaded from: classes4.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new com.google.android.gms.identity.intents.model.b(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21785a;
    public final zat b;

    public zai(int i2, zat zatVar) {
        this.f21785a = i2;
        this.b = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21785a);
        x.X0(parcel, 2, this.b, i2, false);
        x.f1(iE1, parcel);
    }
}
