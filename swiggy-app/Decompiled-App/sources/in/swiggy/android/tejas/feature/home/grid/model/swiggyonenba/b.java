package in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba;

import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String bgColor;
    private final String bgImageId;
    private CTA cta;
    private final FrequencyCappingInfo frequencyCapping;
    private final String headerText;
    private final String headerTextColor;
    private final String id;
    private String imageButtonUrl;
    private final String logoImage;
    private final RemoteLottieItem logoLottieItem;
    private final String subText;
    private final String subTextColor;

    public b(String str, RemoteLottieItem remoteLottieItem, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, FrequencyCappingInfo frequencyCappingInfo, CTA cta) {
        this.id = str;
        this.logoLottieItem = remoteLottieItem;
        this.logoImage = str2;
        this.headerText = str3;
        this.headerTextColor = str4;
        this.bgColor = str5;
        this.bgImageId = str6;
        this.subText = str7;
        this.subTextColor = str8;
        this.imageButtonUrl = str9;
        this.frequencyCapping = frequencyCappingInfo;
        this.cta = cta;
    }

    public final String a() {
        return this.bgImageId;
    }

    public final CTA b() {
        return this.cta;
    }

    public final FrequencyCappingInfo c() {
        return this.frequencyCapping;
    }

    public final String d() {
        return this.headerText;
    }

    public final String e() {
        return this.headerTextColor;
    }

    public final String f() {
        return this.id;
    }

    public final String g() {
        return this.imageButtonUrl;
    }

    public final String h() {
        return this.logoImage;
    }

    public final RemoteLottieItem i() {
        return this.logoLottieItem;
    }

    public final String j() {
        return this.subText;
    }

    public final String k() {
        return this.subTextColor;
    }
}
