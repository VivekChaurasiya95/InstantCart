package in.swiggy.android.commonsui.viewpager;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
class RectanglePageIndicator$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<RectanglePageIndicator$SavedState> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33010a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f33010a);
    }
}
