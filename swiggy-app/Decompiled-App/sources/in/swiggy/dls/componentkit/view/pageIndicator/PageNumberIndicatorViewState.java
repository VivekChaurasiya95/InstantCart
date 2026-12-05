package in.swiggy.dls.componentkit.view.pageIndicator;

import android.os.Parcel;
import android.view.View;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/dls/componentkit/view/pageIndicator/PageNumberIndicatorViewState;", "Landroid/view/View$BaseSavedState;", "CREATOR", "in/swiggy/dls/componentkit/view/pageIndicator/c", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageNumberIndicatorViewState extends View.BaseSavedState {

    @NotNull
    public static final c CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82301a;
    public int b;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f82301a);
        parcel.writeInt(this.b);
    }
}
