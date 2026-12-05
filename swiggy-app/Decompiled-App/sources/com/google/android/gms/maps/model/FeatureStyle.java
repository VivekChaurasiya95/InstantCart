package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class FeatureStyle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<FeatureStyle> CREATOR = new com.google.android.gms.identity.intents.model.b(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f21218a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f21219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f21220d;

    public FeatureStyle(Integer num, Integer num2, Float f2, Float f3) {
        this.f21218a = num;
        this.b = num2;
        this.f21219c = f2;
        this.f21220d = f3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.V0(parcel, 1, this.f21218a);
        x.V0(parcel, 2, this.b);
        x.S0(parcel, 3, this.f21219c);
        x.S0(parcel, 4, this.f21220d);
        x.f1(iE1, parcel);
    }
}
