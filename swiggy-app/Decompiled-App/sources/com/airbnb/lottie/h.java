package com.airbnb.lottie;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LottieAnimationView.SavedState savedState = new LottieAnimationView.SavedState(parcel);
        savedState.f13962a = parcel.readString();
        savedState.f13963c = parcel.readFloat();
        savedState.f13964d = parcel.readInt() == 1;
        savedState.f13965e = parcel.readString();
        savedState.f13966f = parcel.readInt();
        savedState.f13967g = parcel.readInt();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new LottieAnimationView.SavedState[i2];
    }
}
