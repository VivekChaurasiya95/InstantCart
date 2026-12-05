package in.swiggy.android.track.v4.data.pharma.model;

import androidx.appcompat.widget.a1;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StylizedText f66577a;
    public final StylizedText b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f66578c;

    public d(StylizedText stylizedText, StylizedText stylizedText2, List list) {
        list.getClass();
        this.f66577a = stylizedText;
        this.b = stylizedText2;
        this.f66578c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66577a, dVar.f66577a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f66578c, dVar.f66578c);
    }

    public final int hashCode() {
        StylizedText stylizedText = this.f66577a;
        int iHashCode = (stylizedText == null ? 0 : stylizedText.hashCode()) * 31;
        StylizedText stylizedText2 = this.b;
        return this.f66578c.hashCode() + ((iHashCode + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderSectionEntity(leftTitle=");
        sb.append(this.f66577a);
        sb.append(", rightTitle=");
        sb.append(this.b);
        sb.append(", imageIds=");
        return a1.m(sb, this.f66578c, ")");
    }
}
