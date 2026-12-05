package in.swiggy.dls.common_component_kit.view.dotIndicator;

import android.os.Parcel;
import android.view.View;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/dls/common_component_kit/view/dotIndicator/DotIndicatorViewState;", "Landroid/view/View$BaseSavedState;", "CREATOR", "in/swiggy/dls/common_component_kit/view/dotIndicator/a", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DotIndicatorViewState extends View.BaseSavedState {

    @NotNull
    public static final a CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79859a;
    public int b;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f79859a);
        parcel.writeInt(this.b);
    }
}
