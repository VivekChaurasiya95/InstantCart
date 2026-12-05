package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.databinding.o;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new o(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21124a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21125c;

    public LocationSettingsRequest(ArrayList arrayList, boolean z, boolean z2) {
        this.f21124a = arrayList;
        this.b = z;
        this.f21125c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, Collections.unmodifiableList(this.f21124a), false);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21125c ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
