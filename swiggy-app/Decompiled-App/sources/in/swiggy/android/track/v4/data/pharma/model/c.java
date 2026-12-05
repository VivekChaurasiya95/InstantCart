package in.swiggy.android.track.v4.data.pharma.model;

import com.swiggy.gandalf.widgets.v2.StylizedText;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StylizedText f66574a;
    public final StylizedText b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.superbutton.model.a f66575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66576d;

    public c(StylizedText stylizedText, StylizedText stylizedText2, in.swiggy.android.tejas.feature.superbutton.model.a aVar, boolean z) {
        this.f66574a = stylizedText;
        this.b = stylizedText2;
        this.f66575c = aVar;
        this.f66576d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66574a, cVar.f66574a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f66575c, cVar.f66575c) && this.f66576d == cVar.f66576d;
    }

    public final int hashCode() {
        StylizedText stylizedText = this.f66574a;
        int iHashCode = (stylizedText == null ? 0 : stylizedText.hashCode()) * 31;
        StylizedText stylizedText2 = this.b;
        int iHashCode2 = (iHashCode + (stylizedText2 == null ? 0 : stylizedText2.hashCode())) * 31;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar = this.f66575c;
        return Boolean.hashCode(this.f66576d) + ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CalloutWidgetItemEntity(title=" + this.f66574a + ", subTitle=" + this.b + ", button=" + this.f66575c + ", shouldShowDivider=" + this.f66576d + ")";
    }
}
