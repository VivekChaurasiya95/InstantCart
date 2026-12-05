package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83206a;

    public a(String str) {
        this.f83206a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f83206a, ((a) obj).f83206a);
    }

    public final int hashCode() {
        String str = this.f83206a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("CategoryCta(link=", this.f83206a, ")");
    }
}
