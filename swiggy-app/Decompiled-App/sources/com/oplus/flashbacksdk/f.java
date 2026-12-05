package com.oplus.flashbacksdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        FlashViewsManager$TextSizeAction flashViewsManager$TextSizeAction = new FlashViewsManager$TextSizeAction();
        flashViewsManager$TextSizeAction.f25076a = parcel.readInt();
        flashViewsManager$TextSizeAction.b = parcel.readInt();
        flashViewsManager$TextSizeAction.f25077c = parcel.readFloat();
        return flashViewsManager$TextSizeAction;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlashViewsManager$TextSizeAction[i2];
    }
}
