package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class SleepClassifyEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepClassifyEvent> CREATOR = new com.google.android.gms.identity.intents.model.a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21132a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21139i;

    public SleepClassifyEvent(int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, int i9) {
        this.f21132a = i2;
        this.b = i3;
        this.f21133c = i4;
        this.f21134d = i5;
        this.f21135e = i6;
        this.f21136f = i7;
        this.f21137g = i8;
        this.f21138h = z;
        this.f21139i = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepClassifyEvent)) {
            return false;
        }
        SleepClassifyEvent sleepClassifyEvent = (SleepClassifyEvent) obj;
        return this.f21132a == sleepClassifyEvent.f21132a && this.b == sleepClassifyEvent.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21132a), Integer.valueOf(this.b)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f21132a);
        sb.append(" Conf:");
        sb.append(this.b);
        sb.append(" Motion:");
        sb.append(this.f21133c);
        return androidx.camera.camera2.internal.l.u(sb, " Light:", this.f21134d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21132a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21133c);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f21134d);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f21135e);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f21136f);
        x.d1(parcel, 7, 4);
        parcel.writeInt(this.f21137g);
        x.d1(parcel, 8, 4);
        parcel.writeInt(this.f21138h ? 1 : 0);
        x.d1(parcel, 9, 4);
        parcel.writeInt(this.f21139i);
        x.f1(iE1, parcel);
    }
}
