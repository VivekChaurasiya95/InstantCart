package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class UserAddress extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<UserAddress> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21065a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f21070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f21071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f21072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f21073j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f21074k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f21075l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21076m;
    public String n;
    public String o;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.f21065a, false);
        x.Y0(parcel, 3, this.b, false);
        x.Y0(parcel, 4, this.f21066c, false);
        x.Y0(parcel, 5, this.f21067d, false);
        x.Y0(parcel, 6, this.f21068e, false);
        x.Y0(parcel, 7, this.f21069f, false);
        x.Y0(parcel, 8, this.f21070g, false);
        x.Y0(parcel, 9, this.f21071h, false);
        x.Y0(parcel, 10, this.f21072i, false);
        x.Y0(parcel, 11, this.f21073j, false);
        x.Y0(parcel, 12, this.f21074k, false);
        x.Y0(parcel, 13, this.f21075l, false);
        boolean z = this.f21076m;
        x.d1(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        x.Y0(parcel, 15, this.n, false);
        x.Y0(parcel, 16, this.o, false);
        x.f1(iE1, parcel);
    }
}
