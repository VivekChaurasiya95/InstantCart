package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.databinding.r;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.y0;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new r(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17978a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17979c;

    public IcyInfo(Parcel parcel) {
        byte[] bArrCreateByteArray = parcel.createByteArray();
        bArrCreateByteArray.getClass();
        this.f17978a = bArrCreateByteArray;
        this.b = parcel.readString();
        this.f17979c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f17978a, ((IcyInfo) obj).f17978a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f17978a);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final void k0(y0 y0Var) {
        String str = this.b;
        if (str != null) {
            y0Var.f19926a = str;
        }
    }

    public final String toString() {
        return l.r(w.w("ICY: title=\"", this.b, "\", url=\"", this.f17979c, "\", rawMetadata.length=\""), this.f17978a.length, "\"");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByteArray(this.f17978a);
        parcel.writeString(this.b);
        parcel.writeString(this.f17979c);
    }

    public IcyInfo(String str, String str2, byte[] bArr) {
        this.f17978a = bArr;
        this.b = str;
        this.f17979c = str2;
    }
}
