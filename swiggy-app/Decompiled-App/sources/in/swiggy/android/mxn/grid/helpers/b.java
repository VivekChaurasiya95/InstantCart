package in.swiggy.android.mxn.grid.helpers;

import androidx.appcompat.widget.a1;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59399a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f59400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f59401d;

    public b(String str, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, Map map) {
        this.f59399a = str;
        this.b = doTextInfoV2;
        this.f59400c = doTextInfoV3;
        this.f59401d = map;
    }

    public final String a() {
        return this.f59399a;
    }

    public final Map b() {
        return this.f59401d;
    }

    public final DoTextInfoV2 c() {
        return this.f59400c;
    }

    public final DoTextInfoV2 d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        Object objValueOf = Float.valueOf(1.0f);
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f59399a, bVar.f59399a) && objValueOf.equals(objValueOf) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f59400c, bVar.f59400c) && Intrinsics.e(this.f59401d, bVar.f59401d);
    }

    public final int hashCode() {
        String str = this.f59399a;
        int iHashCode = (Float.valueOf(1.0f).hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        DoTextInfoV2 doTextInfoV2 = this.b;
        int iHashCode2 = (iHashCode + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV3 = this.f59400c;
        int iHashCode3 = (iHashCode2 + (doTextInfoV3 == null ? 0 : doTextInfoV3.hashCode())) * 31;
        Map map = this.f59401d;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        Float fValueOf = Float.valueOf(1.0f);
        StringBuilder sb = new StringBuilder("ChildDataInfo(imageUrl=");
        sb.append(this.f59399a);
        sb.append(", opacity=");
        sb.append(fValueOf);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", subTitle=");
        sb.append(this.f59400c);
        sb.append(", mapOfGradientStyle=");
        return a1.n(sb, this.f59401d, ")");
    }
}
