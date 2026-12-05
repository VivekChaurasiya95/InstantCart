package in.swiggy.android.mxn.grid.nativemxn;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        GridScrollBarViewState gridScrollBarViewState = new GridScrollBarViewState(parcel);
        gridScrollBarViewState.f59427a = parcel.readFloat();
        return gridScrollBarViewState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new GridScrollBarViewState[i2];
    }
}
