package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.maps.model.j;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new j(24);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18009c;

    /* JADX WARN: Illegal instructions before constructor call */
    public UrlLinkFrame(Parcel parcel) {
        String string = parcel.readString();
        int i2 = x.f19759a;
        super(string);
        this.b = parcel.readString();
        this.f18009c = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && UrlLinkFrame.class == obj.getClass()) {
            UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
            if (this.f18000a.equals(urlLinkFrame.f18000a) && x.a(this.b, urlLinkFrame.b) && x.a(this.f18009c, urlLinkFrame.f18009c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = w.b(527, 31, this.f18000a);
        String str = this.b;
        int iHashCode = (iB + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f18009c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public final String toString() {
        String str = this.f18000a;
        int iB = k.b(6, str);
        String str2 = this.f18009c;
        StringBuilder sb = new StringBuilder(k.b(iB, str2));
        sb.append(str);
        sb.append(": url=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f18000a);
        parcel.writeString(this.b);
        parcel.writeString(this.f18009c);
    }

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.f18009c = str3;
    }
}
