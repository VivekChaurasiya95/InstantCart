package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zaa extends AbstractSafeParcelable implements r {
    public static final Parcelable.Creator<zaa> CREATOR = new com.google.android.gms.identity.intents.model.b(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21782a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f21783c;

    public zaa(int i2, int i3, Intent intent) {
        this.f21782a = i2;
        this.b = i3;
        this.f21783c = intent;
    }

    @Override // com.google.android.gms.common.api.r
    public final Status getStatus() {
        return this.b == 0 ? Status.f20586e : Status.f20590i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21782a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.X0(parcel, 3, this.f21783c, i2, false);
        x.f1(iE1, parcel);
    }
}
