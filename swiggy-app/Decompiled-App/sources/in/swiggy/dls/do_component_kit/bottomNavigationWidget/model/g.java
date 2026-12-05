package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f82414a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CornerRadius f82415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f82416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f82417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f82418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.c f82419g;

    public g(l lVar, j jVar, CornerRadius cornerRadius, a aVar, b bVar, h hVar, in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.c cVar) {
        this.f82414a = lVar;
        this.b = jVar;
        this.f82415c = cornerRadius;
        this.f82416d = aVar;
        this.f82417e = bVar;
        this.f82418f = hVar;
        this.f82419g = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f82414a, gVar.f82414a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f82415c, gVar.f82415c) && Intrinsics.e(this.f82416d, gVar.f82416d) && Intrinsics.e(this.f82417e, gVar.f82417e) && Intrinsics.e(this.f82418f, gVar.f82418f) && Intrinsics.e(this.f82419g, gVar.f82419g);
    }

    public final int hashCode() {
        l lVar = this.f82414a;
        int iHashCode = (lVar == null ? 0 : lVar.hashCode()) * 31;
        j jVar = this.b;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        CornerRadius cornerRadius = this.f82415c;
        int iHashCode3 = (iHashCode2 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        a aVar = this.f82416d;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        b bVar = this.f82417e;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        h hVar = this.f82418f;
        int iHashCode6 = (iHashCode5 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.c cVar = this.f82419g;
        return iHashCode6 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "ContainerStyle(padding=" + this.f82414a + ", margin=" + this.b + ", cornerRadius=" + this.f82415c + ", background=" + this.f82416d + ", borderStyle=" + this.f82417e + ", dimension=" + this.f82418f + ", gradientStyle=" + this.f82419g + ")";
    }
}
