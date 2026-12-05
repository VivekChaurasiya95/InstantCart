package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import com.google.android.exoplayer2.util.x;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new r(23);
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f18005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f18006f;

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.b = parcel.readInt();
        this.f18003c = parcel.readInt();
        this.f18004d = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        int i2 = x.f19759a;
        this.f18005e = iArrCreateIntArray;
        this.f18006f = parcel.createIntArray();
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MlltFrame.class == obj.getClass()) {
            MlltFrame mlltFrame = (MlltFrame) obj;
            if (this.b == mlltFrame.b && this.f18003c == mlltFrame.f18003c && this.f18004d == mlltFrame.f18004d && Arrays.equals(this.f18005e, mlltFrame.f18005e) && Arrays.equals(this.f18006f, mlltFrame.f18006f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f18006f) + ((Arrays.hashCode(this.f18005e) + ((((((527 + this.b) * 31) + this.f18003c) * 31) + this.f18004d) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.f18003c);
        parcel.writeInt(this.f18004d);
        parcel.writeIntArray(this.f18005e);
        parcel.writeIntArray(this.f18006f);
    }

    public MlltFrame(int i2, int[] iArr, int i3, int[] iArr2, int i4) {
        super("MLLT");
        this.b = i2;
        this.f18003c = i3;
        this.f18004d = i4;
        this.f18005e = iArr;
        this.f18006f = iArr2;
    }
}
