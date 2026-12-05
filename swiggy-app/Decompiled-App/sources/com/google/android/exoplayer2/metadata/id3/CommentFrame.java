package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.maps.model.j;

/* JADX INFO: loaded from: classes3.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new j(21);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17996d;

    public CommentFrame(Parcel parcel) {
        super("COMM");
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.b = string;
        this.f17995c = parcel.readString();
        this.f17996d = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CommentFrame.class == obj.getClass()) {
            CommentFrame commentFrame = (CommentFrame) obj;
            if (x.a(this.f17995c, commentFrame.f17995c) && x.a(this.b, commentFrame.b) && x.a(this.f17996d, commentFrame.f17996d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17995c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17996d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public final String toString() {
        String str = this.f18000a;
        int iB = k.b(25, str);
        String str2 = this.b;
        int iB2 = k.b(iB, str2);
        String str3 = this.f17995c;
        StringBuilder sb = new StringBuilder(k.b(iB2, str3));
        sb.append(str);
        sb.append(": language=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f18000a);
        parcel.writeString(this.b);
        parcel.writeString(this.f17996d);
    }

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.f17995c = str2;
        this.f17996d = str3;
    }
}
