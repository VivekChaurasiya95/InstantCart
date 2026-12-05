package com.google.android.gms.ads.internal.util.client;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class VersionInfoParcel extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VersionInfoParcel> CREATOR = new com.google.android.exoplayer2.offline.b(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20212a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20215e;

    /* JADX WARN: Illegal instructions before constructor call */
    public VersionInfoParcel(int i2, int i3) {
        StringBuilder sbU = w.u("afma-sdk-a-v", CLConstants.DOT_SALT_DELIMETER, i2, i3, CLConstants.DOT_SALT_DELIMETER);
        sbU.append("0");
        this(sbU.toString(), i2, i3, true, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.f20212a, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20213c);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20214d ? 1 : 0);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f20215e ? 1 : 0);
        x.f1(iE1, parcel);
    }

    public VersionInfoParcel(String str, int i2, int i3, boolean z, boolean z2) {
        this.f20212a = str;
        this.b = i2;
        this.f20213c = i3;
        this.f20214d = z;
        this.f20215e = z2;
    }
}
