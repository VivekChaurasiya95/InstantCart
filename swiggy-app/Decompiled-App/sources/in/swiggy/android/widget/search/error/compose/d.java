package in.swiggy.android.widget.search.error.compose;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f78124d;

    public d(String str, a aVar) {
        this.f78123c = str;
        this.f78124d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f78123c, dVar.f78123c) && Intrinsics.e(this.f78124d, dVar.f78124d);
    }

    public final int hashCode() {
        return this.f78124d.hashCode() + (this.f78123c.hashCode() * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "search_error";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78123c;
    }

    public final String toString() {
        return "SearchErrorUiItem(id=" + this.f78123c + ", presentation=" + this.f78124d + ")";
    }
}
