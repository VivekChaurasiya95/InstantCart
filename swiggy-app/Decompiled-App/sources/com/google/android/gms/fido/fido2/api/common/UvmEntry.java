package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class UvmEntry extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UvmEntry> CREATOR = new com.google.android.gms.common.moduleinstall.b(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21021a;
    public final short b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f21022c;

    public UvmEntry(int i2, short s, short s2) {
        this.f21021a = i2;
        this.b = s;
        this.f21022c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UvmEntry)) {
            return false;
        }
        UvmEntry uvmEntry = (UvmEntry) obj;
        return this.f21021a == uvmEntry.f21021a && this.b == uvmEntry.b && this.f21022c == uvmEntry.f21022c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21021a), Short.valueOf(this.b), Short.valueOf(this.f21022c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21021a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21022c);
        x.f1(iE1, parcel);
    }
}
