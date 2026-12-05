package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.b;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbud extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbud> CREATOR = new zzbue();
    public final View zza;
    public final Map zzb;

    public zzbud(IBinder iBinder, IBinder iBinder2) {
        this.zza = (View) b.k(b.d(iBinder));
        this.zzb = (Map) b.k(b.d(iBinder2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        View view = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.T0(parcel, 1, new b(view).asBinder());
        x.T0(parcel, 2, new b(this.zzb).asBinder());
        x.f1(iE1, parcel);
    }
}
