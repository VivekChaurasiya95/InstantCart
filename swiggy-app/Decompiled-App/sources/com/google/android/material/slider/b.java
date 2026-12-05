package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        BaseSlider$SliderState baseSlider$SliderState = new BaseSlider$SliderState(parcel);
        baseSlider$SliderState.f22381a = parcel.readFloat();
        baseSlider$SliderState.b = parcel.readFloat();
        ArrayList arrayList = new ArrayList();
        baseSlider$SliderState.f22382c = arrayList;
        parcel.readList(arrayList, Float.class.getClassLoader());
        baseSlider$SliderState.f22383d = parcel.readFloat();
        baseSlider$SliderState.f22384e = parcel.createBooleanArray()[0];
        return baseSlider$SliderState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new BaseSlider$SliderState[i2];
    }
}
