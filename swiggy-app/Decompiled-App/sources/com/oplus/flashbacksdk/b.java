package com.oplus.flashbacksdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        FlashViewsManager$ButtonColorAction flashViewsManager$ButtonColorAction = new FlashViewsManager$ButtonColorAction();
        flashViewsManager$ButtonColorAction.f25076a = parcel.readInt();
        flashViewsManager$ButtonColorAction.b = parcel.readInt();
        return flashViewsManager$ButtonColorAction;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlashViewsManager$ButtonColorAction[i2];
    }
}
