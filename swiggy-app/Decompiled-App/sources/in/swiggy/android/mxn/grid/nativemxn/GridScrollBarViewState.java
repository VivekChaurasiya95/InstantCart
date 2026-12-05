package in.swiggy.android.mxn.grid.nativemxn;

import android.os.Parcel;
import android.view.View;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/mxn/grid/nativemxn/GridScrollBarViewState;", "Landroid/view/View$BaseSavedState;", "CREATOR", "in/swiggy/android/mxn/grid/nativemxn/e", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridScrollBarViewState extends View.BaseSavedState {

    @NotNull
    public static final e CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f59427a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        super.writeToParcel(parcel, i2);
        parcel.writeFloat(this.f59427a);
    }
}
