package in.swiggy.dls.componentkit.scenes.datamodel;

import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f81964a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f81965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f81966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f81967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TitleRenderPosition f81968f;

    public f(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, DoTextInfoV2 doTextInfoV4, c cVar, g gVar, TitleRenderPosition titleRenderPosition) {
        titleRenderPosition.getClass();
        this.f81964a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f81965c = doTextInfoV4;
        this.f81966d = cVar;
        this.f81967e = gVar;
        this.f81968f = titleRenderPosition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f81964a.equals(fVar.f81964a) && this.b.equals(fVar.b) && this.f81965c.equals(fVar.f81965c) && Intrinsics.e(this.f81966d, fVar.f81966d) && this.f81967e.equals(fVar.f81967e) && this.f81968f == fVar.f81968f;
    }

    public final int hashCode() {
        int iA = n0.a(this.f81965c, n0.a(this.b, this.f81964a.hashCode() * 31, 31), 31);
        c cVar = this.f81966d;
        return this.f81968f.hashCode() + ((this.f81967e.hashCode() + ((iA + (cVar == null ? 0 : cVar.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "DynamicCountdownTimerDataModel(title=" + this.f81964a + ", subtitle=" + this.b + ", description=" + this.f81965c + ", countDown=" + this.f81966d + ", overlayGradient=" + this.f81967e + ", titleRenderPosition=" + this.f81968f + ")";
    }
}
