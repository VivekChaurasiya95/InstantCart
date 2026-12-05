package in.swiggy.dls.componentkit.view.pageIndicator;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        PageNumberIndicatorViewState pageNumberIndicatorViewState = new PageNumberIndicatorViewState(parcel);
        pageNumberIndicatorViewState.f82301a = parcel.readInt();
        pageNumberIndicatorViewState.b = parcel.readInt();
        return pageNumberIndicatorViewState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new PageNumberIndicatorViewState[i2];
    }
}
