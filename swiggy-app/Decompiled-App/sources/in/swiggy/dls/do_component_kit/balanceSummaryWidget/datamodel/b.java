package in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel;

import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82364a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.tooltip.a f82365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f82366d;

    public b(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, in.swiggy.dls.common_component_kit.model.tooltip.a aVar, e eVar) {
        this.f82364a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f82365c = aVar;
        this.f82366d = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f82364a.equals(bVar.f82364a) && this.b.equals(bVar.b) && Intrinsics.e(this.f82365c, bVar.f82365c) && Intrinsics.e(this.f82366d, bVar.f82366d);
    }

    public final int hashCode() {
        int iA = n0.a(this.b, this.f82364a.hashCode() * 31, 31);
        in.swiggy.dls.common_component_kit.model.tooltip.a aVar = this.f82365c;
        int iHashCode = (iA + (aVar == null ? 0 : aVar.hashCode())) * 31;
        e eVar = this.f82366d;
        return iHashCode + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "StepTextSubText(text=" + this.f82364a + ", subtext=" + this.b + ", tooltip=" + this.f82365c + ", icon=" + this.f82366d + ")";
    }
}
