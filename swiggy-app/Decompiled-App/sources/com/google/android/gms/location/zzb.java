package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new com.google.android.gms.identity.intents.model.a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21160a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WorkSource f21161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f21163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f21166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f21167i;

    public zzb(long j2, boolean z, WorkSource workSource, String str, int[] iArr, boolean z2, String str2, long j3, String str3) {
        this.f21160a = j2;
        this.b = z;
        this.f21161c = workSource;
        this.f21162d = str;
        this.f21163e = iArr;
        this.f21164f = z2;
        this.f21165g = str2;
        this.f21166h = j3;
        this.f21167i = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 8);
        parcel.writeLong(this.f21160a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x.X0(parcel, 3, this.f21161c, i2, false);
        x.Y0(parcel, 4, this.f21162d, false);
        x.U0(parcel, 5, this.f21163e, false);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f21164f ? 1 : 0);
        x.Y0(parcel, 7, this.f21165g, false);
        x.d1(parcel, 8, 8);
        parcel.writeLong(this.f21166h);
        x.Y0(parcel, 9, this.f21167i, false);
        x.f1(iE1, parcel);
    }
}
