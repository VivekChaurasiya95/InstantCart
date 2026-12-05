package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new com.google.android.gms.identity.intents.model.b(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f21745a;

    public zzak(Bundle bundle) {
        this.f21745a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.O0(parcel, 1, this.f21745a, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
