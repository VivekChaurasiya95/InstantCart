package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Timer;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010%\u001a\u00020\u000fHÆ\u0003J]\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffer;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subText", "logoCtx", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "timer", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "expiredTooltip", "Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "offerIds", "", "", "header", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OfferHeader;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OfferHeader;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubText", "getLogoCtx", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "getTimer", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "getExpiredTooltip", "()Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "getOfferIds", "()Ljava/util/List;", "getHeader", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OfferHeader;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantOffer {
    private final ToolTipInfoEntity expiredTooltip;

    @NotNull
    private final OfferHeader header;
    private final LogoCtx logoCtx;

    @NotNull
    private final List<String> offerIds;
    private final TextInfoV2 subText;

    @NotNull
    private final TextInfoV2 text;
    private final Timer timer;

    public RestaurantOffer(@NotNull TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, LogoCtx logoCtx, Timer timer, ToolTipInfoEntity toolTipInfoEntity, @NotNull List<String> list, @NotNull OfferHeader offerHeader) {
        textInfoV2.getClass();
        list.getClass();
        offerHeader.getClass();
        this.text = textInfoV2;
        this.subText = textInfoV3;
        this.logoCtx = logoCtx;
        this.timer = timer;
        this.expiredTooltip = toolTipInfoEntity;
        this.offerIds = list;
        this.header = offerHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RestaurantOffer copy$default(RestaurantOffer restaurantOffer, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, LogoCtx logoCtx, Timer timer, ToolTipInfoEntity toolTipInfoEntity, List list, OfferHeader offerHeader, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = restaurantOffer.text;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = restaurantOffer.subText;
        }
        if ((i2 & 4) != 0) {
            logoCtx = restaurantOffer.logoCtx;
        }
        if ((i2 & 8) != 0) {
            timer = restaurantOffer.timer;
        }
        if ((i2 & 16) != 0) {
            toolTipInfoEntity = restaurantOffer.expiredTooltip;
        }
        if ((i2 & 32) != 0) {
            list = restaurantOffer.offerIds;
        }
        if ((i2 & 64) != 0) {
            offerHeader = restaurantOffer.header;
        }
        List list2 = list;
        OfferHeader offerHeader2 = offerHeader;
        ToolTipInfoEntity toolTipInfoEntity2 = toolTipInfoEntity;
        LogoCtx logoCtx2 = logoCtx;
        return restaurantOffer.copy(textInfoV2, textInfoV3, logoCtx2, timer, toolTipInfoEntity2, list2, offerHeader2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LogoCtx getLogoCtx() {
        return this.logoCtx;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Timer getTimer() {
        return this.timer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ToolTipInfoEntity getExpiredTooltip() {
        return this.expiredTooltip;
    }

    @NotNull
    public final List<String> component6() {
        return this.offerIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OfferHeader getHeader() {
        return this.header;
    }

    @NotNull
    public final RestaurantOffer copy(@NotNull TextInfoV2 text, TextInfoV2 subText, LogoCtx logoCtx, Timer timer, ToolTipInfoEntity expiredTooltip, @NotNull List<String> offerIds, @NotNull OfferHeader header) {
        text.getClass();
        offerIds.getClass();
        header.getClass();
        return new RestaurantOffer(text, subText, logoCtx, timer, expiredTooltip, offerIds, header);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantOffer)) {
            return false;
        }
        RestaurantOffer restaurantOffer = (RestaurantOffer) other;
        return Intrinsics.e(this.text, restaurantOffer.text) && Intrinsics.e(this.subText, restaurantOffer.subText) && Intrinsics.e(this.logoCtx, restaurantOffer.logoCtx) && Intrinsics.e(this.timer, restaurantOffer.timer) && Intrinsics.e(this.expiredTooltip, restaurantOffer.expiredTooltip) && Intrinsics.e(this.offerIds, restaurantOffer.offerIds) && Intrinsics.e(this.header, restaurantOffer.header);
    }

    public final ToolTipInfoEntity getExpiredTooltip() {
        return this.expiredTooltip;
    }

    @NotNull
    public final OfferHeader getHeader() {
        return this.header;
    }

    public final LogoCtx getLogoCtx() {
        return this.logoCtx;
    }

    @NotNull
    public final List<String> getOfferIds() {
        return this.offerIds;
    }

    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    @NotNull
    public final TextInfoV2 getText() {
        return this.text;
    }

    public final Timer getTimer() {
        return this.timer;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        TextInfoV2 textInfoV2 = this.subText;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        LogoCtx logoCtx = this.logoCtx;
        int iHashCode3 = (iHashCode2 + (logoCtx == null ? 0 : logoCtx.hashCode())) * 31;
        Timer timer = this.timer;
        int iHashCode4 = (iHashCode3 + (timer == null ? 0 : timer.hashCode())) * 31;
        ToolTipInfoEntity toolTipInfoEntity = this.expiredTooltip;
        return this.header.hashCode() + l.d((iHashCode4 + (toolTipInfoEntity != null ? toolTipInfoEntity.hashCode() : 0)) * 31, 31, this.offerIds);
    }

    @NotNull
    public String toString() {
        return "RestaurantOffer(text=" + this.text + ", subText=" + this.subText + ", logoCtx=" + this.logoCtx + ", timer=" + this.timer + ", expiredTooltip=" + this.expiredTooltip + ", offerIds=" + this.offerIds + ", header=" + this.header + ")";
    }
}
