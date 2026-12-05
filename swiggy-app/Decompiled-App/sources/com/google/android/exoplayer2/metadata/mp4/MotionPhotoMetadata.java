package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.gms.maps.model.j;

/* JADX INFO: loaded from: classes3.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new j(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18017a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18020e;

    public MotionPhotoMetadata(Parcel parcel) {
        this.f18017a = parcel.readLong();
        this.b = parcel.readLong();
        this.f18018c = parcel.readLong();
        this.f18019d = parcel.readLong();
        this.f18020e = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MotionPhotoMetadata.class == obj.getClass()) {
            MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
            if (this.f18017a == motionPhotoMetadata.f18017a && this.b == motionPhotoMetadata.b && this.f18018c == motionPhotoMetadata.f18018c && this.f18019d == motionPhotoMetadata.f18019d && this.f18020e == motionPhotoMetadata.f18020e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f18017a;
        long j3 = this.b;
        int i2 = (((int) (j3 ^ (j3 >>> 32))) + ((((int) (j2 ^ (j2 >>> 32))) + 527) * 31)) * 31;
        long j4 = this.f18018c;
        int i3 = (((int) (j4 ^ (j4 >>> 32))) + i2) * 31;
        long j5 = this.f18019d;
        int i4 = (((int) (j5 ^ (j5 >>> 32))) + i3) * 31;
        long j6 = this.f18020e;
        return ((int) (j6 ^ (j6 >>> 32))) + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(218);
        sb.append("Motion photo metadata: photoStartPosition=");
        sb.append(this.f18017a);
        sb.append(", photoSize=");
        sb.append(this.b);
        l.C(this.f18018c, ", photoPresentationTimestampUs=", ", videoStartPosition=", sb);
        sb.append(this.f18019d);
        sb.append(", videoSize=");
        sb.append(this.f18020e);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f18017a);
        parcel.writeLong(this.b);
        parcel.writeLong(this.f18018c);
        parcel.writeLong(this.f18019d);
        parcel.writeLong(this.f18020e);
    }

    public MotionPhotoMetadata(long j2, long j3, long j4, long j5, long j6) {
        this.f18017a = j2;
        this.b = j3;
        this.f18018c = j4;
        this.f18019d = j5;
        this.f18020e = j6;
    }
}
