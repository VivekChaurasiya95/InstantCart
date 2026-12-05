package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f83215a;

    public e(c cVar) {
        this.f83215a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f83215a, ((e) obj).f83215a);
    }

    public final int hashCode() {
        c cVar = this.f83215a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public final String toString() {
        return "SideNavContainerStyle(gradientStyle=" + this.f83215a + ")";
    }
}
