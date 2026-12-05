package com.oplus.flashbacksdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        FlashViewsManager$TextAction flashViewsManager$TextAction = new FlashViewsManager$TextAction();
        flashViewsManager$TextAction.f25076a = parcel.readInt();
        flashViewsManager$TextAction.b = parcel.readString();
        return flashViewsManager$TextAction;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlashViewsManager$TextAction[i2];
    }
}
