package in.swiggy.dls.common_component_kit.model.tooltip;

import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f79709a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f79710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f79711d;

    public a(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, e eVar, b bVar) {
        this.f79709a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f79710c = eVar;
        this.f79711d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f79709a, aVar.f79709a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f79710c, aVar.f79710c) && Intrinsics.e(this.f79711d, aVar.f79711d);
    }

    public final int hashCode() {
        DoTextInfoV2 doTextInfoV2 = this.f79709a;
        int iHashCode = (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode()) * 31;
        DoTextInfoV2 doTextInfoV3 = this.b;
        int iHashCode2 = (iHashCode + (doTextInfoV3 == null ? 0 : doTextInfoV3.hashCode())) * 31;
        e eVar = this.f79710c;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        b bVar = this.f79711d;
        return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "DynamicTooltipEntity(title=" + this.f79709a + ", description=" + this.b + ", thumbnailIcon=" + this.f79710c + ", frequencyCapping=" + this.f79711d + ")";
    }
}
