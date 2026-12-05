package com.oplus.flashbacksdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        FlashViewsManager$OnClickAction flashViewsManager$OnClickAction = new FlashViewsManager$OnClickAction();
        flashViewsManager$OnClickAction.f25076a = parcel.readInt();
        flashViewsManager$OnClickAction.b = parcel.readInt();
        return flashViewsManager$OnClickAction;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlashViewsManager$OnClickAction[i2];
    }
}
