package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new com.google.android.gms.common.moduleinstall.b(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21029a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f21030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f21031d;

    public zzq(long j2, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f21029a = j2;
        c0.i(bArr);
        this.b = bArr;
        c0.i(bArr2);
        this.f21030c = bArr2;
        c0.i(bArr3);
        this.f21031d = bArr3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.f21029a == zzqVar.f21029a && Arrays.equals(this.b, zzqVar.b) && Arrays.equals(this.f21030c, zzqVar.f21030c) && Arrays.equals(this.f21031d, zzqVar.f21031d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f21029a), this.b, this.f21030c, this.f21031d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 8);
        parcel.writeLong(this.f21029a);
        x.P0(parcel, 2, this.b, false);
        x.P0(parcel, 3, this.f21030c, false);
        x.P0(parcel, 4, this.f21031d, false);
        x.f1(iE1, parcel);
    }
}
