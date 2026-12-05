package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import com.google.android.exoplayer2.util.x;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new r(21);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f17993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Id3Frame[] f17994f;

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.b = string;
        this.f17991c = parcel.readByte() != 0;
        this.f17992d = parcel.readByte() != 0;
        this.f17993e = parcel.createStringArray();
        int i3 = parcel.readInt();
        this.f17994f = new Id3Frame[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f17994f[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterTocFrame.class == obj.getClass()) {
            ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
            if (this.f17991c == chapterTocFrame.f17991c && this.f17992d == chapterTocFrame.f17992d && x.a(this.b, chapterTocFrame.b) && Arrays.equals(this.f17993e, chapterTocFrame.f17993e) && Arrays.equals(this.f17994f, chapterTocFrame.f17994f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (((527 + (this.f17991c ? 1 : 0)) * 31) + (this.f17992d ? 1 : 0)) * 31;
        String str = this.b;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.b);
        parcel.writeByte(this.f17991c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17992d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f17993e);
        Id3Frame[] id3FrameArr = this.f17994f;
        parcel.writeInt(id3FrameArr.length);
        for (Id3Frame id3Frame : id3FrameArr) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.b = str;
        this.f17991c = z;
        this.f17992d = z2;
        this.f17993e = strArr;
        this.f17994f = id3FrameArr;
    }
}
