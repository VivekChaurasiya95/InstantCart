package androidx.slidingpanelayout.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;

/* JADX INFO: loaded from: classes3.dex */
class SlidingPaneLayout$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<SlidingPaneLayout$SavedState> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11989d;

    public SlidingPaneLayout$SavedState(Parcel parcel) {
        super(parcel, null);
        this.f11988c = parcel.readInt() != 0;
        this.f11989d = parcel.readInt();
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f11988c ? 1 : 0);
        parcel.writeInt(this.f11989d);
    }
}
