package in.swiggy.android.commonsui.viewpager.circleIndicator;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        CirclePageIndicator.SavedState savedState = new CirclePageIndicator.SavedState(parcel);
        savedState.f33025a = parcel.readInt();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new CirclePageIndicator.SavedState[i2];
    }
}
