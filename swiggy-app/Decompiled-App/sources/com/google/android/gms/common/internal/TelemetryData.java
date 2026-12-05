package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TelemetryData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TelemetryData> CREATOR = new com.google.android.exoplayer2.scheduler.a(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20749a;
    public List b;

    public TelemetryData(int i2, List list) {
        this.f20749a = i2;
        this.b = list;
    }

    public final int a() {
        return this.f20749a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20749a);
        com.facebook.internal.x.c1(parcel, 2, this.b, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public final List x1() {
        return this.b;
    }

    public final void y1(MethodInvocation methodInvocation) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(methodInvocation);
    }
}
