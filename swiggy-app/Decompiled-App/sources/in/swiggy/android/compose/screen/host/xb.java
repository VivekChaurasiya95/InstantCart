package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class xb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35904a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Relevance f35905c;

    public xb(List list, Set set, Relevance relevance) {
        list.getClass();
        set.getClass();
        this.f35904a = list;
        this.b = set;
        this.f35905c = relevance;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb)) {
            return false;
        }
        xb xbVar = (xb) obj;
        return Intrinsics.e(this.f35904a, xbVar.f35904a) && Intrinsics.e(this.b, xbVar.b) && Intrinsics.e(this.f35905c, xbVar.f35905c);
    }

    public final int hashCode() {
        int iC = androidx.compose.ui.unit.a.c(this.b, this.f35904a.hashCode() * 31, 31);
        Relevance relevance = this.f35905c;
        return iC + (relevance == null ? 0 : relevance.hashCode());
    }

    public final String toString() {
        return "MenuFilterContext(filters=" + this.f35904a + ", availableFilterIds=" + this.b + ", relevance=" + this.f35905c + ")";
    }
}
