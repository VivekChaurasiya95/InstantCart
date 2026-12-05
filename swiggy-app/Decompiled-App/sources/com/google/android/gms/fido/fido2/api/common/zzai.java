package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new com.google.android.gms.common.moduleinstall.b(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f21026a;

    public zzai(byte[][] bArr) {
        c0.a(bArr != null);
        c0.a(1 == ((bArr.length & 1) ^ 1));
        int i2 = 0;
        while (i2 < bArr.length) {
            c0.a(i2 == 0 || bArr[i2] != null);
            int i3 = i2 + 1;
            c0.a(bArr[i3] != null);
            int length = bArr[i3].length;
            c0.a(length == 32 || length == 64);
            i2 += 2;
        }
        this.f21026a = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzai) {
            return Arrays.deepEquals(this.f21026a, ((zzai) obj).f21026a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (byte[] bArr : this.f21026a) {
            iHashCode ^= Arrays.hashCode(new Object[]{bArr});
        }
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Q0(parcel, 1, this.f21026a);
        x.f1(iE1, parcel);
    }
}
