package com.oplus.flashbacksdk;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        FlashViewsManager$BitmapResAction flashViewsManager$BitmapResAction = new FlashViewsManager$BitmapResAction();
        flashViewsManager$BitmapResAction.f25076a = parcel.readInt();
        flashViewsManager$BitmapResAction.b = new WeakReference(Bitmap.CREATOR.createFromParcel(parcel));
        return flashViewsManager$BitmapResAction;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlashViewsManager$BitmapResAction[i2];
    }
}
