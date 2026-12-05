package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class StyleSpan extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StyleSpan> CREATOR = new com.google.android.gms.identity.intents.model.a(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StrokeStyle f21289a;
    public final double b;

    public StyleSpan(StrokeStyle strokeStyle, double d2) {
        if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            com.google.gson.internal.c.t("A style must be applied to some segments on a polyline.");
            throw null;
        }
        this.f21289a = strokeStyle;
        this.b = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21289a, i2, false);
        x.d1(parcel, 3, 8);
        parcel.writeDouble(this.b);
        x.f1(iE1, parcel);
    }
}
