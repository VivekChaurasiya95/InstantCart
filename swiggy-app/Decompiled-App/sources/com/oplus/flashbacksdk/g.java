package com.oplus.flashbacksdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        FlashViewsManager$ViewVisibilityAction flashViewsManager$ViewVisibilityAction = new FlashViewsManager$ViewVisibilityAction();
        flashViewsManager$ViewVisibilityAction.f25076a = parcel.readInt();
        flashViewsManager$ViewVisibilityAction.b = parcel.readInt();
        return flashViewsManager$ViewVisibilityAction;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlashViewsManager$ViewVisibilityAction[i2];
    }
}
