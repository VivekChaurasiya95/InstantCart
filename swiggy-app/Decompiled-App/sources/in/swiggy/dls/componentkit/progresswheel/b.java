package in.swiggy.dls.componentkit.progresswheel;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        DlsCkProgressWheel.WheelSavedState wheelSavedState = new DlsCkProgressWheel.WheelSavedState(parcel);
        wheelSavedState.f81551a = parcel.readFloat();
        wheelSavedState.b = parcel.readFloat();
        wheelSavedState.f81552c = parcel.readByte() != 0;
        wheelSavedState.f81553d = parcel.readFloat();
        wheelSavedState.f81554e = parcel.readInt();
        wheelSavedState.f81555f = parcel.readInt();
        wheelSavedState.f81556g = parcel.readInt();
        wheelSavedState.f81557h = parcel.readInt();
        wheelSavedState.f81558i = parcel.readInt();
        wheelSavedState.f81559j = parcel.readByte() != 0;
        wheelSavedState.f81560k = parcel.readByte() != 0;
        return wheelSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new DlsCkProgressWheel.WheelSavedState[i2];
    }
}
