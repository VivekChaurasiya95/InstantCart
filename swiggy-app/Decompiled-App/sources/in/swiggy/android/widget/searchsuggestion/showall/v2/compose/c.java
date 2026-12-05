package in.swiggy.android.widget.searchsuggestion.showall.v2.compose;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f78293d;

    public c(String str, kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        this.f78292c = str;
        this.f78293d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f78292c, cVar.f78292c) && Intrinsics.e(this.f78293d, cVar.f78293d);
    }

    public final int hashCode() {
        return this.f78293d.hashCode() + (this.f78292c.hashCode() * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "search_suggestion_show_all_v2";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78292c;
    }

    public final String toString() {
        return "ShowAllSuggestionV2UiItem(id=" + this.f78292c + ", titleSegments=" + this.f78293d + ")";
    }
}
