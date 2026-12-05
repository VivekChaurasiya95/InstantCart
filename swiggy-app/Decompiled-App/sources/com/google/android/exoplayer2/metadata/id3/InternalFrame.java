package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.maps.model.j;

/* JADX INFO: loaded from: classes3.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new j(22);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18002d;

    public InternalFrame(Parcel parcel) {
        super("----");
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.b = string;
        this.f18001c = parcel.readString();
        this.f18002d = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && InternalFrame.class == obj.getClass()) {
            InternalFrame internalFrame = (InternalFrame) obj;
            if (x.a(this.f18001c, internalFrame.f18001c) && x.a(this.b, internalFrame.b) && x.a(this.f18002d, internalFrame.f18002d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f18001c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f18002d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public final String toString() {
        String str = this.f18000a;
        int iB = k.b(23, str);
        String str2 = this.b;
        int iB2 = k.b(iB, str2);
        String str3 = this.f18001c;
        StringBuilder sb = new StringBuilder(k.b(iB2, str3));
        sb.append(str);
        sb.append(": domain=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f18000a);
        parcel.writeString(this.b);
        parcel.writeString(this.f18002d);
    }

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.f18001c = str2;
        this.f18002d = str3;
    }
}
