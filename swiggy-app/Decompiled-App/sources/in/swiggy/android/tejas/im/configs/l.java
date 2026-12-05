package in.swiggy.android.tejas.im.configs;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    @NotNull
    private final CTA printCta;

    public l(CTA cta) {
        this.printCta = cta;
    }

    public final CTA a() {
        return this.printCta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.e(this.printCta, ((l) obj).printCta);
    }

    public final int hashCode() {
        return this.printCta.hashCode();
    }

    public final String toString() {
        return "PrintDetails(printCta=" + this.printCta + ")";
    }
}
