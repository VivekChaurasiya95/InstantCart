package in.swiggy.android.commonsui.viewpager;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        RectanglePageIndicator$SavedState rectanglePageIndicator$SavedState = new RectanglePageIndicator$SavedState(parcel);
        rectanglePageIndicator$SavedState.f33010a = parcel.readInt();
        return rectanglePageIndicator$SavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new RectanglePageIndicator$SavedState[i2];
    }
}
