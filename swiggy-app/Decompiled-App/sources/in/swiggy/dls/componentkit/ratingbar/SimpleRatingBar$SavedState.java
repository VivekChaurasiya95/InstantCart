package in.swiggy.dls.componentkit.ratingbar;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
class SimpleRatingBar$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<SimpleRatingBar$SavedState> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f81570a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeFloat(this.f81570a);
    }
}
