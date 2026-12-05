package in.swiggy.android.widget.clustercard.itemwidget.tab;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CTA f69408a;

    public f(CTA cta) {
        this.f69408a = cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f69408a, ((f) obj).f69408a);
    }

    public final int hashCode() {
        CTA cta = this.f69408a;
        if (cta == null) {
            return 0;
        }
        return cta.hashCode();
    }

    public final String toString() {
        return "LoadedEmpty(fetchedFooterCta=" + this.f69408a + ")";
    }
}
