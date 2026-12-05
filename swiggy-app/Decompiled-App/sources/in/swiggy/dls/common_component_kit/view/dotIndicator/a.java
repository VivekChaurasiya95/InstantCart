package in.swiggy.dls.common_component_kit.view.dotIndicator;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        DotIndicatorViewState dotIndicatorViewState = new DotIndicatorViewState(parcel);
        dotIndicatorViewState.f79859a = parcel.readInt();
        dotIndicatorViewState.b = parcel.readInt();
        return dotIndicatorViewState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new DotIndicatorViewState[i2];
    }
}
