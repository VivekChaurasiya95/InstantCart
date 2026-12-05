package in.swiggy.android.tejas.commons.feature.home.model.eatapp;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/eatapp/DynamicBannerEntity;", "", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subText", "iconUrl", "", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "logo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "backgroundImageId", "footer", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "logoStyle", "Lin/swiggy/android/tejas/commons/feature/home/model/eatapp/DynamicBannerLogoStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/home/model/eatapp/DynamicBannerLogoStyle;)V", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getText", "getSubText", "getIconUrl", "()Ljava/lang/String;", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getLogo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "getBackgroundImageId", "getFooter", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getLogoStyle", "()Lin/swiggy/android/tejas/commons/feature/home/model/eatapp/DynamicBannerLogoStyle;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicBannerEntity {
    private final CTA action;
    private final AnalyticsData analyticsData;
    private final String backgroundImageId;
    private final TextInfoV2 footer;
    private final String iconUrl;
    private final LogoCtx logo;
    private final DynamicBannerLogoStyle logoStyle;
    private final TextInfoV2 subText;
    private final TextInfoV2 text;
    private final TextInfoV2 title;

    public /* synthetic */ DynamicBannerEntity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, String str, CTA cta, LogoCtx logoCtx, String str2, TextInfoV2 textInfoV5, AnalyticsData analyticsData, DynamicBannerLogoStyle dynamicBannerLogoStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfoV2, (i2 & 2) != 0 ? null : textInfoV3, (i2 & 4) != 0 ? null : textInfoV4, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : logoCtx, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? null : textInfoV5, (i2 & 256) != 0 ? null : analyticsData, (i2 & 512) != 0 ? null : dynamicBannerLogoStyle);
    }

    public final CTA getAction() {
        return this.action;
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final String getBackgroundImageId() {
        return this.backgroundImageId;
    }

    public final TextInfoV2 getFooter() {
        return this.footer;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final LogoCtx getLogo() {
        return this.logo;
    }

    public final DynamicBannerLogoStyle getLogoStyle() {
        return this.logoStyle;
    }

    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public DynamicBannerEntity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, String str, CTA cta, LogoCtx logoCtx, String str2, TextInfoV2 textInfoV5, AnalyticsData analyticsData, DynamicBannerLogoStyle dynamicBannerLogoStyle) {
        this.title = textInfoV2;
        this.text = textInfoV3;
        this.subText = textInfoV4;
        this.iconUrl = str;
        this.action = cta;
        this.logo = logoCtx;
        this.backgroundImageId = str2;
        this.footer = textInfoV5;
        this.analyticsData = analyticsData;
        this.logoStyle = dynamicBannerLogoStyle;
    }

    public DynamicBannerEntity() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }
}
