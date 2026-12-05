package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class MethodInvocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new com.google.android.exoplayer2.offline.b(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20737a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f20740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f20744i;

    public MethodInvocation(int i2, int i3, int i4, long j2, long j3, String str, String str2, int i5, int i6) {
        this.f20737a = i2;
        this.b = i3;
        this.f20738c = i4;
        this.f20739d = j2;
        this.f20740e = j3;
        this.f20741f = str;
        this.f20742g = str2;
        this.f20743h = i5;
        this.f20744i = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20737a);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20738c);
        com.facebook.internal.x.d1(parcel, 4, 8);
        parcel.writeLong(this.f20739d);
        com.facebook.internal.x.d1(parcel, 5, 8);
        parcel.writeLong(this.f20740e);
        com.facebook.internal.x.Y0(parcel, 6, this.f20741f, false);
        com.facebook.internal.x.Y0(parcel, 7, this.f20742g, false);
        com.facebook.internal.x.d1(parcel, 8, 4);
        parcel.writeInt(this.f20743h);
        com.facebook.internal.x.d1(parcel, 9, 4);
        parcel.writeInt(this.f20744i);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
