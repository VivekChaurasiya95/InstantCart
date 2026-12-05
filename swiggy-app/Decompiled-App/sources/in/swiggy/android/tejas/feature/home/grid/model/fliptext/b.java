package in.swiggy.android.tejas.feature.home.grid.model.fliptext;

import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String bgImage;
    private CTA cta;
    private final String ctaImage;
    private final RemoteLottieItem ctaLottieItem;
    private final String id;
    private final String logoImage;
    private final RemoteLottieItem logoLottieItem;
    private final Label.Alignment textAlignment;
    private final String title;
    private String titleColor;

    public b(String str, RemoteLottieItem remoteLottieItem, String str2, RemoteLottieItem remoteLottieItem2, String str3, String str4, String str5, String str6, CTA cta, Label.Alignment alignment) {
        this.id = str;
        this.logoLottieItem = remoteLottieItem;
        this.logoImage = str2;
        this.ctaLottieItem = remoteLottieItem2;
        this.ctaImage = str3;
        this.bgImage = str4;
        this.title = str5;
        this.titleColor = str6;
        this.cta = cta;
        this.textAlignment = alignment;
    }

    public final String a() {
        return this.bgImage;
    }

    public final CTA b() {
        return this.cta;
    }

    public final String c() {
        return this.ctaImage;
    }

    public final RemoteLottieItem d() {
        return this.ctaLottieItem;
    }

    public final String e() {
        return this.id;
    }

    public final String f() {
        return this.logoImage;
    }

    public final RemoteLottieItem g() {
        return this.logoLottieItem;
    }

    public final Label.Alignment h() {
        return this.textAlignment;
    }

    public final String i() {
        return this.title;
    }

    public final String j() {
        return this.titleColor;
    }
}
