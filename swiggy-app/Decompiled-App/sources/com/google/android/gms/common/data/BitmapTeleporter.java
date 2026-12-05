package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.exoplayer2.scheduler.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new a(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20696a;
    public ParcelFileDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20697c;

    public BitmapTeleporter(int i2, ParcelFileDescriptor parcelFileDescriptor, int i3) {
        this.f20696a = i2;
        this.b = parcelFileDescriptor;
        this.f20697c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        if (this.b == null) {
            c0.i(null);
            throw null;
        }
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20696a);
        x.X0(parcel, 2, this.b, i2 | 1, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20697c);
        x.f1(iE1, parcel);
        this.b = null;
    }
}
