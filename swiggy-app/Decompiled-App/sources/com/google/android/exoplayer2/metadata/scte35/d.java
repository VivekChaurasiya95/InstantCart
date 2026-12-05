package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18047a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f18051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f18055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18056k;

    public d(Parcel parcel) {
        this.f18047a = parcel.readLong();
        this.b = parcel.readByte() == 1;
        this.f18048c = parcel.readByte() == 1;
        this.f18049d = parcel.readByte() == 1;
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new c(parcel.readInt(), parcel.readLong()));
        }
        this.f18051f = Collections.unmodifiableList(arrayList);
        this.f18050e = parcel.readLong();
        this.f18052g = parcel.readByte() == 1;
        this.f18053h = parcel.readLong();
        this.f18054i = parcel.readInt();
        this.f18055j = parcel.readInt();
        this.f18056k = parcel.readInt();
    }

    public d(long j2, boolean z, boolean z2, boolean z3, ArrayList arrayList, long j3, boolean z4, long j4, int i2, int i3, int i4) {
        this.f18047a = j2;
        this.b = z;
        this.f18048c = z2;
        this.f18049d = z3;
        this.f18051f = Collections.unmodifiableList(arrayList);
        this.f18050e = j3;
        this.f18052g = z4;
        this.f18053h = j4;
        this.f18054i = i2;
        this.f18055j = i3;
        this.f18056k = i4;
    }
}
