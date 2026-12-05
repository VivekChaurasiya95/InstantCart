package com.oplus.flashbacksdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        FlashViewsManager$TextColorAction flashViewsManager$TextColorAction = new FlashViewsManager$TextColorAction();
        flashViewsManager$TextColorAction.f25076a = parcel.readInt();
        flashViewsManager$TextColorAction.b = parcel.readInt();
        return flashViewsManager$TextColorAction;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlashViewsManager$TextColorAction[i2];
    }
}
