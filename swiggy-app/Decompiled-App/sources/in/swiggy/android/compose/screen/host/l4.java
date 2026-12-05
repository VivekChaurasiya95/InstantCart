package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public final class l4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new GiftDimension.RelativeToContainerWidth(parcel.readFloat());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new GiftDimension.RelativeToContainerWidth[i2];
    }
}
