package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.x;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new r(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18014a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18016d;

    public MdtaMetadataEntry(Parcel parcel) {
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.f18014a = string;
        this.b = parcel.createByteArray();
        this.f18015c = parcel.readInt();
        this.f18016d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MdtaMetadataEntry.class == obj.getClass()) {
            MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
            if (this.f18014a.equals(mdtaMetadataEntry.f18014a) && Arrays.equals(this.b, mdtaMetadataEntry.b) && this.f18015c == mdtaMetadataEntry.f18015c && this.f18016d == mdtaMetadataEntry.f18016d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + w.b(527, 31, this.f18014a)) * 31) + this.f18015c) * 31) + this.f18016d;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f18014a);
        return strValueOf.length() != 0 ? "mdta: key=".concat(strValueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f18014a);
        parcel.writeByteArray(this.b);
        parcel.writeInt(this.f18015c);
        parcel.writeInt(this.f18016d);
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i2, int i3) {
        this.f18014a = str;
        this.b = bArr;
        this.f18015c = i2;
        this.f18016d = i3;
    }
}
