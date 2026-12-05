package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.bumptech.glide.util.a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.y0;
import com.google.android.gms.maps.model.j;
import com.google.common.base.i;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new j(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17965a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f17971h;

    public PictureFrame(Parcel parcel) {
        this.f17965a = parcel.readInt();
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.b = string;
        this.f17966c = parcel.readString();
        this.f17967d = parcel.readInt();
        this.f17968e = parcel.readInt();
        this.f17969f = parcel.readInt();
        this.f17970g = parcel.readInt();
        this.f17971h = parcel.createByteArray();
    }

    public static PictureFrame a(a aVar) {
        int iD = aVar.d();
        String strO = aVar.o(aVar.d(), i.f22912a);
        String strO2 = aVar.o(aVar.d(), i.f22913c);
        int iD2 = aVar.d();
        int iD3 = aVar.d();
        int iD4 = aVar.d();
        int iD5 = aVar.d();
        int iD6 = aVar.d();
        byte[] bArr = new byte[iD6];
        aVar.c(0, bArr, iD6);
        return new PictureFrame(iD, strO, strO2, iD2, iD3, iD4, iD5, bArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PictureFrame.class == obj.getClass()) {
            PictureFrame pictureFrame = (PictureFrame) obj;
            if (this.f17965a == pictureFrame.f17965a && this.b.equals(pictureFrame.b) && this.f17966c.equals(pictureFrame.f17966c) && this.f17967d == pictureFrame.f17967d && this.f17968e == pictureFrame.f17968e && this.f17969f == pictureFrame.f17969f && this.f17970g == pictureFrame.f17970g && Arrays.equals(this.f17971h, pictureFrame.f17971h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f17971h) + ((((((((w.b(w.b((527 + this.f17965a) * 31, 31, this.b), 31, this.f17966c) + this.f17967d) * 31) + this.f17968e) * 31) + this.f17969f) * 31) + this.f17970g) * 31);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final void k0(y0 y0Var) {
        y0Var.a(this.f17965a, this.f17971h);
    }

    public final String toString() {
        String str = this.b;
        int iB = k.b(32, str);
        String str2 = this.f17966c;
        StringBuilder sb = new StringBuilder(k.b(iB, str2));
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f17965a);
        parcel.writeString(this.b);
        parcel.writeString(this.f17966c);
        parcel.writeInt(this.f17967d);
        parcel.writeInt(this.f17968e);
        parcel.writeInt(this.f17969f);
        parcel.writeInt(this.f17970g);
        parcel.writeByteArray(this.f17971h);
    }

    public PictureFrame(int i2, String str, String str2, int i3, int i4, int i5, int i6, byte[] bArr) {
        this.f17965a = i2;
        this.b = str;
        this.f17966c = str2;
        this.f17967d = i3;
        this.f17968e = i4;
        this.f17969f = i5;
        this.f17970g = i6;
        this.f17971h = bArr;
    }
}
