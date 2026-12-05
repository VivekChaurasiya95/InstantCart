package in.swiggy.android.track.v4.utils;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends f {
    public final CTA b;

    public c(CTA cta) {
        super(cta);
        this.b = cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.b, ((c) obj).b);
    }

    public final int hashCode() {
        CTA cta = this.b;
        if (cta == null) {
            return 0;
        }
        return cta.hashCode();
    }

    public final String toString() {
        return "Destination(destinationCta=" + this.b + ")";
    }
}
