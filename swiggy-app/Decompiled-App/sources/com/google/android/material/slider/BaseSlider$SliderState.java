package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22381a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f22382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22384e;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeFloat(this.f22381a);
        parcel.writeFloat(this.b);
        parcel.writeList(this.f22382c);
        parcel.writeFloat(this.f22383d);
        parcel.writeBooleanArray(new boolean[]{this.f22384e});
    }
}
