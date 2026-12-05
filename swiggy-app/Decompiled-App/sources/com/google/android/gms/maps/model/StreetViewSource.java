package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class StreetViewSource extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewSource> CREATOR = new com.google.android.gms.identity.intents.model.a(12);
    public static final StreetViewSource b = new StreetViewSource(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21284a;

    public StreetViewSource(int i2) {
        this.f21284a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StreetViewSource) && this.f21284a == ((StreetViewSource) obj).f21284a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21284a)});
    }

    public final String toString() {
        String strJ;
        int i2 = this.f21284a;
        if (i2 != 0) {
            strJ = i2 != 1 ? l.j(i2, "UNKNOWN(", ")") : "OUTDOOR";
        } else {
            strJ = "DEFAULT";
        }
        return "StreetViewSource:".concat(strJ);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.f21284a);
        x.f1(iE1, parcel);
    }
}
