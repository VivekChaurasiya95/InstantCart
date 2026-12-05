package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.y0;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new r(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17972a;
    public final String b;

    public VorbisComment(Parcel parcel) {
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.f17972a = string;
        this.b = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.f17972a.equals(vorbisComment.f17972a) && this.b.equals(vorbisComment.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + w.b(527, 31, this.f17972a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final void k0(y0 y0Var) {
        String str = this.f17972a;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 62359119:
                if (str.equals("ALBUM")) {
                    b = 0;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b = 1;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b = 2;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b = 3;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b = 4;
                }
                break;
        }
        String str2 = this.b;
        switch (b) {
            case 0:
                y0Var.f19927c = str2;
                break;
            case 1:
                y0Var.f19926a = str2;
                break;
            case 2:
                y0Var.f19931g = str2;
                break;
            case 3:
                y0Var.f19928d = str2;
                break;
            case 4:
                y0Var.b = str2;
                break;
        }
    }

    public final String toString() {
        String str = this.f17972a;
        int iB = k.b(5, str);
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(k.b(iB, str2));
        sb.append("VC: ");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f17972a);
        parcel.writeString(this.b);
    }

    public VorbisComment(String str, String str2) {
        this.f17972a = str;
        this.b = str2;
    }
}
