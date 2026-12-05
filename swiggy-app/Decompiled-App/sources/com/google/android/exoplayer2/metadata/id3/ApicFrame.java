package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.y0;
import com.google.android.gms.maps.model.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new j(19);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17985e;

    public ApicFrame(Parcel parcel) {
        super("APIC");
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.b = string;
        this.f17983c = parcel.readString();
        this.f17984d = parcel.readInt();
        this.f17985e = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ApicFrame.class == obj.getClass()) {
            ApicFrame apicFrame = (ApicFrame) obj;
            if (this.f17984d == apicFrame.f17984d && x.a(this.b, apicFrame.b) && x.a(this.f17983c, apicFrame.f17983c) && Arrays.equals(this.f17985e, apicFrame.f17985e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (527 + this.f17984d) * 31;
        String str = this.b;
        int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17983c;
        return Arrays.hashCode(this.f17985e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final void k0(y0 y0Var) {
        y0Var.a(this.f17984d, this.f17985e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public final String toString() {
        String str = this.f18000a;
        int iB = k.b(25, str);
        String str2 = this.b;
        int iB2 = k.b(iB, str2);
        String str3 = this.f17983c;
        StringBuilder sb = new StringBuilder(k.b(iB2, str3));
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.b);
        parcel.writeString(this.f17983c);
        parcel.writeInt(this.f17984d);
        parcel.writeByteArray(this.f17985e);
    }

    public ApicFrame(int i2, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.f17983c = str2;
        this.f17984d = i2;
        this.f17985e = bArr;
    }
}
