package com.google.mlkit.vision.common.internal;

import android.graphics.Matrix;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class VisionImageMetadataParcel extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new zzg();
    public final int height;
    public final int rotation;
    public final long timestampMillis;
    public final int width;
    public final int zza;

    public VisionImageMetadataParcel(int i2, int i3, int i4, long j2, int i5) {
        this.width = i2;
        this.height = i3;
        this.zza = i4;
        this.timestampMillis = j2;
        this.rotation = i5;
    }

    public Matrix getUprightRotationMatrix() {
        return ImageUtils.getInstance().getUprightRotationMatrix(this.width, this.height, this.rotation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.width;
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        int i4 = this.height;
        x.d1(parcel, 2, 4);
        parcel.writeInt(i4);
        int i5 = this.zza;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i5);
        long j2 = this.timestampMillis;
        x.d1(parcel, 4, 8);
        parcel.writeLong(j2);
        int i6 = this.rotation;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i6);
        x.f1(iE1, parcel);
    }
}
