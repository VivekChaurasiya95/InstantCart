package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class ModuleAvailabilityResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleAvailabilityResponse> CREATOR = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20827a;
    public final int b;

    public ModuleAvailabilityResponse(boolean z, int i2) {
        this.f20827a = z;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20827a ? 1 : 0);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.f1(iE1, parcel);
    }
}
