package in.swiggy.android.widget.presearchquery.compose;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f76228a;

    public o(kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        this.f76228a = bVar;
    }

    public final String a() {
        return CollectionsKt.b0(this.f76228a, "", null, null, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(2), 30);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f76228a, ((o) obj).f76228a);
    }

    public final int hashCode() {
        return this.f76228a.hashCode();
    }

    public final String toString() {
        return "PreSearchQueryTitle(segments=" + this.f76228a + ")";
    }
}
