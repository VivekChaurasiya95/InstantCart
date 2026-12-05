package in.swiggy.android.tejas.feature.listing.faq.model;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final CTA hyperlink;
    private final String subTitle;
    private final String title;

    public b(String str, String str2, CTA cta) {
        this.title = str;
        this.subTitle = str2;
        this.hyperlink = cta;
    }

    public final CTA a() {
        return this.hyperlink;
    }

    public final String b() {
        return this.subTitle;
    }

    public final String c() {
        return this.title;
    }
}
