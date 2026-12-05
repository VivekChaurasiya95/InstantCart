package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new com.google.android.gms.common.moduleinstall.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20913a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f20916e;

    public zzr(boolean z, String str, int i2, int i3, long j2) {
        this.f20913a = z;
        this.b = str;
        this.f20914c = in.swiggy.android.restaurantlistingpage.repeatitems.e.K(i2) - 1;
        int i4 = 1;
        int[] iArr = {1, 2, 3};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr[i5];
            int i7 = i6 - 1;
            if (i6 == 0) {
                throw null;
            }
            if (i7 == i3) {
                i4 = i6;
                break;
            }
        }
        this.f20915d = i4 - 1;
        this.f20916e = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20913a ? 1 : 0);
        x.Y0(parcel, 2, this.b, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20914c);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20915d);
        x.d1(parcel, 5, 8);
        parcel.writeLong(this.f20916e);
        x.f1(iE1, parcel);
    }

    public final boolean zza() {
        return this.f20913a;
    }

    public final String zzb() {
        return this.b;
    }

    public final int zzd() {
        return in.swiggy.android.restaurantlistingpage.repeatitems.e.K(this.f20914c);
    }

    public final int zze() {
        int[] iArr = {1, 2, 3};
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == this.f20915d) {
                return i3;
            }
        }
        return 1;
    }
}
