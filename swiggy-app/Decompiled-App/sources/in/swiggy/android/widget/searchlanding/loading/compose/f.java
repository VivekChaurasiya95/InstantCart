package in.swiggy.android.widget.searchlanding.loading.compose;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f78143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78144d = "search_landing_loading";

    public f(d dVar) {
        this.f78143c = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f78143c, ((f) obj).f78143c);
    }

    public final int hashCode() {
        return this.f78143c.hashCode();
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "search_landing_loading";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78144d;
    }

    public final String toString() {
        return "SearchLandingLoadingUiItem(presentation=" + this.f78143c + ")";
    }
}
