package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zag extends AbstractSafeParcelable implements r {
    public static final Parcelable.Creator<zag> CREATOR = new com.google.android.gms.identity.intents.model.a(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21784a;
    public final String b;

    public zag(String str, ArrayList arrayList) {
        this.f21784a = arrayList;
        this.b = str;
    }

    @Override // com.google.android.gms.common.api.r
    public final Status getStatus() {
        return this.b != null ? Status.f20586e : Status.f20590i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.a1(parcel, 1, this.f21784a);
        x.Y0(parcel, 2, this.b, false);
        x.f1(iE1, parcel);
    }
}
