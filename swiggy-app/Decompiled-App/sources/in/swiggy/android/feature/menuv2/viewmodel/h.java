package in.swiggy.android.feature.menuv2.viewmodel;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CTA f49596a;

    public h(CTA cta) {
        this.f49596a = cta;
    }

    public final boolean a() {
        return x.q(this.f49596a.getType(), "deeplink", true);
    }
}
