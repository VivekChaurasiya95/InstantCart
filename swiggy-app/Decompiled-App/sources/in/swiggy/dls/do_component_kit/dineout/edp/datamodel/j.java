package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82740a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f82743e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f82744f;

    public j(DoTextInfoV2 doTextInfoV2, ArrayList arrayList, String str, String str2, boolean z) {
        this.f82740a = doTextInfoV2;
        this.b = arrayList;
        this.f82741c = str;
        this.f82742d = str2;
        this.f82744f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f82740a.equals(jVar.f82740a) && this.b.equals(jVar.b) && Intrinsics.e(this.f82741c, jVar.f82741c) && Intrinsics.e(this.f82742d, jVar.f82742d) && Intrinsics.e(this.f82743e, jVar.f82743e) && this.f82744f == jVar.f82744f;
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.b, this.f82740a.hashCode() * 31, 31);
        String str = this.f82741c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f82742d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        g gVar = this.f82743e;
        return Boolean.hashCode(this.f82744f) + ((iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        g gVar = this.f82743e;
        StringBuilder sb = new StringBuilder("TnC(title=");
        sb.append(this.f82740a);
        sb.append(", texts=");
        sb.append(this.b);
        sb.append(", description=");
        androidx.compose.ui.unit.a.z(sb, this.f82741c, ", imgUrl=", this.f82742d, ", cacheTncWidgetDataModel=");
        sb.append(gVar);
        sb.append(", isExpanded=");
        sb.append(this.f82744f);
        sb.append(")");
        return sb.toString();
    }
}
