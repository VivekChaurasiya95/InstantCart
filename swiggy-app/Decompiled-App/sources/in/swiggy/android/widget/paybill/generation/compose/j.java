package in.swiggy.android.widget.paybill.generation.compose;

import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76101a;
    public final DoTextInfoV2 b;

    public j(String str, DoTextInfoV2 doTextInfoV2) {
        this.f76101a = str;
        this.b = doTextInfoV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f76101a, jVar.f76101a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        String str = this.f76101a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DoTextInfoV2 doTextInfoV2 = this.b;
        return iHashCode + (doTextInfoV2 != null ? doTextInfoV2.hashCode() : 0);
    }

    public final String toString() {
        return "BillGenerationDescriptionUi(leadingIconId=" + this.f76101a + ", textInfo=" + this.b + ")";
    }
}
