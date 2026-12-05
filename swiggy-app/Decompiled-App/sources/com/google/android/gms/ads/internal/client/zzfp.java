package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfp> CREATOR = new com.google.android.exoplayer2.offline.b(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20166a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzm f20167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20168d;

    public zzfp(String str, int i2, zzm zzmVar, int i3) {
        this.f20166a = str;
        this.b = i2;
        this.f20167c = zzmVar;
        this.f20168d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfp)) {
            return false;
        }
        zzfp zzfpVar = (zzfp) obj;
        return this.f20166a.equals(zzfpVar.f20166a) && this.b == zzfpVar.b && this.f20167c.a(zzfpVar.f20167c);
    }

    public final int hashCode() {
        return Objects.hash(this.f20166a, Integer.valueOf(this.b), this.f20167c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.Y0(parcel, 1, this.f20166a, false);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        com.facebook.internal.x.X0(parcel, 3, this.f20167c, i2, false);
        com.facebook.internal.x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20168d);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
