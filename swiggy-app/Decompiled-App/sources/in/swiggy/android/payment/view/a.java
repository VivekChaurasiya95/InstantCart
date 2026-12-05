package in.swiggy.android.payment.view;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ProgressWheel$WheelSavedState progressWheel$WheelSavedState = new ProgressWheel$WheelSavedState(parcel);
        progressWheel$WheelSavedState.f61821a = parcel.readFloat();
        progressWheel$WheelSavedState.b = parcel.readFloat();
        progressWheel$WheelSavedState.f61822c = parcel.readByte() != 0;
        progressWheel$WheelSavedState.f61823d = parcel.readFloat();
        progressWheel$WheelSavedState.f61824e = parcel.readInt();
        progressWheel$WheelSavedState.f61825f = parcel.readInt();
        progressWheel$WheelSavedState.f61826g = parcel.readInt();
        progressWheel$WheelSavedState.f61827h = parcel.readInt();
        progressWheel$WheelSavedState.f61828i = parcel.readInt();
        progressWheel$WheelSavedState.f61829j = parcel.readByte() != 0;
        progressWheel$WheelSavedState.f61830k = parcel.readByte() != 0;
        return progressWheel$WheelSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new ProgressWheel$WheelSavedState[i2];
    }
}
