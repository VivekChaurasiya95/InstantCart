package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GiftRevealCard;", "", "widgetId", "", "bannerId", EntityTileTextContainer.TITLE, "subTitle", "offer", "Lin/swiggy/android/tejas/commons/listing/grid/model/Offer;", "timer", "Lin/swiggy/android/tejas/commons/listing/grid/model/Timer;", "accessibility", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "action", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "lottieId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/Offer;Lin/swiggy/android/tejas/commons/listing/grid/model/Timer;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;Ljava/lang/String;)V", "getWidgetId", "()Ljava/lang/String;", "getBannerId", "getTitle", "getSubTitle", "getOffer", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Offer;", "getTimer", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Timer;", "getAccessibility", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "getAction", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "getLottieId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GiftRevealCard {

    @SerializedName("accessibility")
    private final AccessibilityData accessibility;

    @SerializedName("action")
    private final CTAInfo action;

    @SerializedName("bannerId")
    private final String bannerId;

    @SerializedName("lottie_id")
    private final String lottieId;

    @SerializedName("offer")
    private final Offer offer;

    @SerializedName("subtitle")
    private final String subTitle;

    @SerializedName("timer")
    private final Timer timer;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("widgetId")
    private final String widgetId;

    public GiftRevealCard(String str, String str2, String str3, String str4, Offer offer, Timer timer, AccessibilityData accessibilityData, CTAInfo cTAInfo, String str5) {
        this.widgetId = str;
        this.bannerId = str2;
        this.title = str3;
        this.subTitle = str4;
        this.offer = offer;
        this.timer = timer;
        this.accessibility = accessibilityData;
        this.action = cTAInfo;
        this.lottieId = str5;
    }

    public static /* synthetic */ GiftRevealCard copy$default(GiftRevealCard giftRevealCard, String str, String str2, String str3, String str4, Offer offer, Timer timer, AccessibilityData accessibilityData, CTAInfo cTAInfo, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = giftRevealCard.widgetId;
        }
        if ((i2 & 2) != 0) {
            str2 = giftRevealCard.bannerId;
        }
        if ((i2 & 4) != 0) {
            str3 = giftRevealCard.title;
        }
        if ((i2 & 8) != 0) {
            str4 = giftRevealCard.subTitle;
        }
        if ((i2 & 16) != 0) {
            offer = giftRevealCard.offer;
        }
        if ((i2 & 32) != 0) {
            timer = giftRevealCard.timer;
        }
        if ((i2 & 64) != 0) {
            accessibilityData = giftRevealCard.accessibility;
        }
        if ((i2 & 128) != 0) {
            cTAInfo = giftRevealCard.action;
        }
        if ((i2 & 256) != 0) {
            str5 = giftRevealCard.lottieId;
        }
        CTAInfo cTAInfo2 = cTAInfo;
        String str6 = str5;
        Timer timer2 = timer;
        AccessibilityData accessibilityData2 = accessibilityData;
        Offer offer2 = offer;
        String str7 = str3;
        return giftRevealCard.copy(str, str2, str7, str4, offer2, timer2, accessibilityData2, cTAInfo2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBannerId() {
        return this.bannerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Timer getTimer() {
        return this.timer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTAInfo getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLottieId() {
        return this.lottieId;
    }

    @NotNull
    public final GiftRevealCard copy(String widgetId, String bannerId, String title, String subTitle, Offer offer, Timer timer, AccessibilityData accessibility, CTAInfo action, String lottieId) {
        return new GiftRevealCard(widgetId, bannerId, title, subTitle, offer, timer, accessibility, action, lottieId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftRevealCard)) {
            return false;
        }
        GiftRevealCard giftRevealCard = (GiftRevealCard) other;
        return Intrinsics.e(this.widgetId, giftRevealCard.widgetId) && Intrinsics.e(this.bannerId, giftRevealCard.bannerId) && Intrinsics.e(this.title, giftRevealCard.title) && Intrinsics.e(this.subTitle, giftRevealCard.subTitle) && Intrinsics.e(this.offer, giftRevealCard.offer) && Intrinsics.e(this.timer, giftRevealCard.timer) && Intrinsics.e(this.accessibility, giftRevealCard.accessibility) && Intrinsics.e(this.action, giftRevealCard.action) && Intrinsics.e(this.lottieId, giftRevealCard.lottieId);
    }

    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    public final CTAInfo getAction() {
        return this.action;
    }

    public final String getBannerId() {
        return this.bannerId;
    }

    public final String getLottieId() {
        return this.lottieId;
    }

    public final Offer getOffer() {
        return this.offer;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final Timer getTimer() {
        return this.timer;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        String str = this.widgetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bannerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Offer offer = this.offer;
        int iHashCode5 = (iHashCode4 + (offer == null ? 0 : offer.hashCode())) * 31;
        Timer timer = this.timer;
        int iHashCode6 = (iHashCode5 + (timer == null ? 0 : timer.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibility;
        int iHashCode7 = (iHashCode6 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31;
        CTAInfo cTAInfo = this.action;
        int iHashCode8 = (iHashCode7 + (cTAInfo == null ? 0 : cTAInfo.hashCode())) * 31;
        String str5 = this.lottieId;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.widgetId;
        String str2 = this.bannerId;
        String str3 = this.title;
        String str4 = this.subTitle;
        Offer offer = this.offer;
        Timer timer = this.timer;
        AccessibilityData accessibilityData = this.accessibility;
        CTAInfo cTAInfo = this.action;
        String str5 = this.lottieId;
        StringBuilder sbW = w.w("GiftRevealCard(widgetId=", str, ", bannerId=", str2, ", title=");
        a.z(sbW, str3, ", subTitle=", str4, ", offer=");
        sbW.append(offer);
        sbW.append(", timer=");
        sbW.append(timer);
        sbW.append(", accessibility=");
        sbW.append(accessibilityData);
        sbW.append(", action=");
        sbW.append(cTAInfo);
        sbW.append(", lottieId=");
        return l.v(sbW, str5, ")");
    }
}
