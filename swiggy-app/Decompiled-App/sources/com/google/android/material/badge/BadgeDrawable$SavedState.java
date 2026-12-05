package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.b;

/* JADX INFO: loaded from: classes4.dex */
public final class BadgeDrawable$SavedState implements Parcelable {
    public static final Parcelable.Creator<BadgeDrawable$SavedState> CREATOR = new b(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21896a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f21904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f21907m;
    public int n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f21896a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f21897c);
        parcel.writeInt(this.f21898d);
        parcel.writeInt(this.f21899e);
        parcel.writeString(this.f21900f.toString());
        parcel.writeInt(this.f21901g);
        parcel.writeInt(this.f21903i);
        parcel.writeInt(this.f21905k);
        parcel.writeInt(this.f21906l);
        parcel.writeInt(this.f21907m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.f21904j ? 1 : 0);
    }
}
