package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.maps.model.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new j(20);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Id3Frame[] f17990g;

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.b = string;
        this.f17986c = parcel.readInt();
        this.f17987d = parcel.readInt();
        this.f17988e = parcel.readLong();
        this.f17989f = parcel.readLong();
        int i3 = parcel.readInt();
        this.f17990g = new Id3Frame[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f17990g[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterFrame.class == obj.getClass()) {
            ChapterFrame chapterFrame = (ChapterFrame) obj;
            if (this.f17986c == chapterFrame.f17986c && this.f17987d == chapterFrame.f17987d && this.f17988e == chapterFrame.f17988e && this.f17989f == chapterFrame.f17989f && x.a(this.b, chapterFrame.b) && Arrays.equals(this.f17990g, chapterFrame.f17990g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (((((((527 + this.f17986c) * 31) + this.f17987d) * 31) + ((int) this.f17988e)) * 31) + ((int) this.f17989f)) * 31;
        String str = this.b;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.b);
        parcel.writeInt(this.f17986c);
        parcel.writeInt(this.f17987d);
        parcel.writeLong(this.f17988e);
        parcel.writeLong(this.f17989f);
        Id3Frame[] id3FrameArr = this.f17990g;
        parcel.writeInt(id3FrameArr.length);
        for (Id3Frame id3Frame : id3FrameArr) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(String str, int i2, int i3, long j2, long j3, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.b = str;
        this.f17986c = i2;
        this.f17987d = i3;
        this.f17988e = j2;
        this.f17989f = j3;
        this.f17990g = id3FrameArr;
    }
}
