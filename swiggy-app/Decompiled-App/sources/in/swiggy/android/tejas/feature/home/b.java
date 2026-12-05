package in.swiggy.android.tejas.feature.home;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private CTA cta;

    @NotNull
    private String message;

    public b(CTA cta, String str) {
        str.getClass();
        this.message = str;
        this.cta = cta;
    }

    public final CTA a() {
        return this.cta;
    }

    public final String b() {
        return this.message;
    }
}
