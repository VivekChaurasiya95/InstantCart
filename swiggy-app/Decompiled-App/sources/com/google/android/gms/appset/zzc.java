package com.google.android.gms.appset;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.o;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new o(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20328a;
    public final int b;

    public zzc(String str, int i2) {
        this.f20328a = str;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20328a, false);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.f1(iE1, parcel);
    }
}
