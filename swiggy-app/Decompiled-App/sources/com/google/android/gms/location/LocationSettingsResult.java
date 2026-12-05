package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements r {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new com.google.android.gms.identity.intents.model.b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f21126a;
    public final LocationSettingsStates b;

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.f21126a = status;
        this.b = locationSettingsStates;
    }

    @Override // com.google.android.gms.common.api.r
    public final Status getStatus() {
        return this.f21126a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.f21126a, i2, false);
        x.X0(parcel, 2, this.b, i2, false);
        x.f1(iE1, parcel);
    }
}
