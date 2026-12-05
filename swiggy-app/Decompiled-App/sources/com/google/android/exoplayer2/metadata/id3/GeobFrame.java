package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.util.x;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new r(22);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17999e;

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.b = string;
        this.f17997c = parcel.readString();
        this.f17998d = parcel.readString();
        this.f17999e = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GeobFrame.class == obj.getClass()) {
            GeobFrame geobFrame = (GeobFrame) obj;
            if (x.a(this.b, geobFrame.b) && x.a(this.f17997c, geobFrame.f17997c) && x.a(this.f17998d, geobFrame.f17998d) && Arrays.equals(this.f17999e, geobFrame.f17999e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17997c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17998d;
        return Arrays.hashCode(this.f17999e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public final String toString() {
        String str = this.f18000a;
        int iB = k.b(36, str);
        String str2 = this.b;
        int iB2 = k.b(iB, str2);
        String str3 = this.f17997c;
        int iB3 = k.b(iB2, str3);
        String str4 = this.f17998d;
        StringBuilder sb = new StringBuilder(k.b(iB3, str4));
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", filename=");
        return w.p(sb, str3, ", description=", str4);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.b);
        parcel.writeString(this.f17997c);
        parcel.writeString(this.f17998d);
        parcel.writeByteArray(this.f17999e);
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.b = str;
        this.f17997c = str2;
        this.f17998d = str3;
        this.f17999e = bArr;
    }
}
