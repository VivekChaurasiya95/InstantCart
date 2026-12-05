package com.google.android.gms.ads.formats;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.ads.internal.client.q0;
import com.google.android.gms.ads.internal.client.r0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class PublisherAdViewOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublisherAdViewOptions> CREATOR = new com.google.android.exoplayer2.scheduler.a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20025a;
    public final r0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f20026c;

    public PublisherAdViewOptions(boolean z, IBinder iBinder, IBinder iBinder2) {
        this.f20025a = z;
        this.b = iBinder != null ? q0.zzd(iBinder) : null;
        this.f20026c = iBinder2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20025a ? 1 : 0);
        r0 r0Var = this.b;
        x.T0(parcel, 2, r0Var == null ? null : r0Var.asBinder());
        x.T0(parcel, 3, this.f20026c);
        x.f1(iE1, parcel);
    }
}
