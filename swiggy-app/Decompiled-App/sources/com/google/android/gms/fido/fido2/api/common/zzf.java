package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new com.google.android.gms.common.moduleinstall.b(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21027a;
    public final byte[] b;

    public zzf(byte[] bArr, byte[] bArr2) {
        this.f21027a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return Arrays.equals(this.f21027a, zzfVar.f21027a) && Arrays.equals(this.b, zzfVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21027a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.P0(parcel, 1, this.f21027a, false);
        x.P0(parcel, 2, this.b, false);
        x.f1(iE1, parcel);
    }
}
