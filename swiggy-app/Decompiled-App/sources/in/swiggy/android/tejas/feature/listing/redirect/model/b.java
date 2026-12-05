package in.swiggy.android.tejas.feature.listing.redirect.model;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final CTA cta;

    public b(CTA cta) {
        this.cta = cta;
    }

    public final CTA a() {
        return this.cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.cta, ((b) obj).cta);
    }

    public final int hashCode() {
        CTA cta = this.cta;
        if (cta == null) {
            return 0;
        }
        return cta.hashCode();
    }

    public final String toString() {
        return "RedirectionItem(cta=" + this.cta + ")";
    }

    public b() {
        this(null);
    }
}
