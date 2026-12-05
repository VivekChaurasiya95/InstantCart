package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class StampStyle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StampStyle> CREATOR = new com.google.android.gms.identity.intents.model.a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f21277a;

    public StampStyle(IBinder iBinder) {
        this.f21277a = new b(com.google.android.gms.dynamic.b.d(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.T0(parcel, 2, this.f21277a.f21300a.asBinder());
        x.f1(iE1, parcel);
    }
}
