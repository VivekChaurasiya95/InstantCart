package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PopupInfo f69954a;

    public r1(PopupInfo popupInfo) {
        popupInfo.getClass();
        this.f69954a = popupInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r1) && Intrinsics.e(this.f69954a, ((r1) obj).f69954a);
    }

    public final int hashCode() {
        return this.f69954a.hashCode();
    }

    public final String toString() {
        return "ShowOfferInfoPopup(popupInfo=" + this.f69954a + ")";
    }
}
