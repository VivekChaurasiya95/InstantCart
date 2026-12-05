package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new com.google.android.gms.identity.intents.model.a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21107a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzac[] f21110e;

    public LocationAvailability(int i2, int i3, int i4, long j2, zzac[] zzacVarArr) {
        this.f21109d = i2 < 1000 ? 0 : 1000;
        this.f21107a = i3;
        this.b = i4;
        this.f21108c = j2;
        this.f21110e = zzacVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f21107a == locationAvailability.f21107a && this.b == locationAvailability.b && this.f21108c == locationAvailability.f21108c && this.f21109d == locationAvailability.f21109d && Arrays.equals(this.f21110e, locationAvailability.f21110e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21109d)});
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("LocationAvailability[", "]", this.f21109d < 1000);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21107a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 8);
        parcel.writeLong(this.f21108c);
        x.d1(parcel, 4, 4);
        int i3 = this.f21109d;
        parcel.writeInt(i3);
        x.b1(parcel, 5, this.f21110e, i2);
        int i4 = i3 >= 1000 ? 0 : 1;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i4);
        x.f1(iE1, parcel);
    }
}
