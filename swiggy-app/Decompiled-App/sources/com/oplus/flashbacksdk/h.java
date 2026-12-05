package com.oplus.flashbacksdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        FlashViewsManager$WinBackgroundColorAction flashViewsManager$WinBackgroundColorAction = new FlashViewsManager$WinBackgroundColorAction();
        flashViewsManager$WinBackgroundColorAction.f25076a = parcel.readInt();
        flashViewsManager$WinBackgroundColorAction.b = parcel.readInt();
        return flashViewsManager$WinBackgroundColorAction;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlashViewsManager$WinBackgroundColorAction[i2];
    }
}
