package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new com.google.android.gms.common.moduleinstall.a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21025a;

    public zzag(String str) {
        c0.i(str);
        this.f21025a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzag) {
            return this.f21025a.equals(((zzag) obj).f21025a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21025a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f21025a, false);
        x.f1(iE1, parcel);
    }
}
