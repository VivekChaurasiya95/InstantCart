package com.google.android.material.bottomappbar;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;

/* JADX INFO: loaded from: classes4.dex */
class BottomAppBar$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<BottomAppBar$SavedState> CREATOR = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21932d;

    public BottomAppBar$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f21931c = parcel.readInt();
        this.f21932d = parcel.readInt() != 0;
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f21931c);
        parcel.writeInt(this.f21932d ? 1 : 0);
    }
}
