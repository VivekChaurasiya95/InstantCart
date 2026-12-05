package in.swiggy.android.track.v4.data.orderitemscallout.model;

import com.swiggy.gandalf.widgets.v2.StylizedText;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StylizedText f66564a;
    public final StylizedText b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StylizedText f66565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66566d;

    public f(StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, boolean z) {
        this.f66564a = stylizedText;
        this.b = stylizedText2;
        this.f66565c = stylizedText3;
        this.f66566d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f66564a, fVar.f66564a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f66565c, fVar.f66565c) && this.f66566d == fVar.f66566d;
    }

    public final int hashCode() {
        StylizedText stylizedText = this.f66564a;
        int iHashCode = (stylizedText == null ? 0 : stylizedText.hashCode()) * 31;
        StylizedText stylizedText2 = this.b;
        int iHashCode2 = (iHashCode + (stylizedText2 == null ? 0 : stylizedText2.hashCode())) * 31;
        StylizedText stylizedText3 = this.f66565c;
        return Boolean.hashCode(this.f66566d) + ((iHashCode2 + (stylizedText3 != null ? stylizedText3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OrderItemsSummaryEntityData(label=" + this.f66564a + ", value=" + this.b + ", description=" + this.f66565c + ", showDivider=" + this.f66566d + ")";
    }
}
