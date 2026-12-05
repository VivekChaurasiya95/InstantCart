package in.swiggy.android.tejas.feature.scratchcards.model;

import com.swiggy.discountgateway.discountshared.v1.Image;
import com.swiggy.discountgateway.discountshared.v1.RewardCampaignType;
import com.swiggy.discountgateway.reward.v1.RewardOffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class y {

    @NotNull
    private final Image backgroundImage;

    @NotNull
    private final String couponCode;

    @NotNull
    private final String ctaLink;

    @NotNull
    private final String ctaText;

    @NotNull
    private final Image logoImage;

    @NotNull
    private final String logoText;

    @NotNull
    private final String orderId;

    @NotNull
    private final Image overlayImage;

    @NotNull
    private final String rewardCampaignId;

    @NotNull
    private final RewardCampaignType rewardCampaignType;

    @NotNull
    private final String rewardOfferId;

    @NotNull
    private final RewardOffer.State state;

    @NotNull
    private final String title;

    public y(String str, String str2, String str3, RewardCampaignType rewardCampaignType, RewardOffer.State state, String str4, String str5, String str6, Image image, String str7, Image image2, Image image3, String str8) {
        str.getClass();
        str2.getClass();
        rewardCampaignType.getClass();
        state.getClass();
        str8.getClass();
        this.rewardOfferId = str;
        this.orderId = str2;
        this.title = str3;
        this.rewardCampaignType = rewardCampaignType;
        this.state = state;
        this.couponCode = str4;
        this.ctaLink = str5;
        this.ctaText = str6;
        this.logoImage = image;
        this.logoText = str7;
        this.overlayImage = image2;
        this.backgroundImage = image3;
        this.rewardCampaignId = str8;
    }

    public final Image a() {
        return this.backgroundImage;
    }

    public final String b() {
        return this.couponCode;
    }

    public final String c() {
        return this.ctaLink;
    }

    public final String d() {
        return this.ctaText;
    }

    public final Image e() {
        return this.logoImage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.rewardOfferId, yVar.rewardOfferId) && Intrinsics.e(this.orderId, yVar.orderId) && Intrinsics.e(this.title, yVar.title) && Intrinsics.e(this.rewardCampaignType, yVar.rewardCampaignType) && Intrinsics.e(this.state, yVar.state) && Intrinsics.e(this.couponCode, yVar.couponCode) && Intrinsics.e(this.ctaLink, yVar.ctaLink) && Intrinsics.e(this.ctaText, yVar.ctaText) && Intrinsics.e(this.logoImage, yVar.logoImage) && Intrinsics.e(this.logoText, yVar.logoText) && Intrinsics.e(this.overlayImage, yVar.overlayImage) && Intrinsics.e(this.backgroundImage, yVar.backgroundImage) && Intrinsics.e(this.rewardCampaignId, yVar.rewardCampaignId);
    }

    public final String f() {
        return this.logoText;
    }

    public final String g() {
        return this.orderId;
    }

    public final Image h() {
        return this.overlayImage;
    }

    public final int hashCode() {
        return this.rewardCampaignId.hashCode() + ((this.backgroundImage.hashCode() + ((this.overlayImage.hashCode() + defpackage.w.b((this.logoImage.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b((this.state.hashCode() + ((this.rewardCampaignType.hashCode() + defpackage.w.b(defpackage.w.b(this.rewardOfferId.hashCode() * 31, 31, this.orderId), 31, this.title)) * 31)) * 31, 31, this.couponCode), 31, this.ctaLink), 31, this.ctaText)) * 31, 31, this.logoText)) * 31)) * 31);
    }

    public final String i() {
        return this.rewardCampaignId;
    }

    public final RewardCampaignType j() {
        return this.rewardCampaignType;
    }

    public final String k() {
        return this.rewardOfferId;
    }

    public final RewardOffer.State l() {
        return this.state;
    }

    public final String m() {
        return this.title;
    }

    public final boolean n() {
        return !Intrinsics.e(this.state, RewardOffer.State.STATE_INVALID.INSTANCE);
    }

    public final String toString() {
        String str = this.rewardOfferId;
        String str2 = this.orderId;
        String str3 = this.title;
        RewardCampaignType rewardCampaignType = this.rewardCampaignType;
        RewardOffer.State state = this.state;
        String str4 = this.couponCode;
        String str5 = this.ctaLink;
        String str6 = this.ctaText;
        Image image = this.logoImage;
        String str7 = this.logoText;
        Image image2 = this.overlayImage;
        Image image3 = this.backgroundImage;
        String str8 = this.rewardCampaignId;
        StringBuilder sbW = defpackage.w.w("RewardOfferInfo(rewardOfferId=", str, ", orderId=", str2, ", title=");
        sbW.append(str3);
        sbW.append(", rewardCampaignType=");
        sbW.append(rewardCampaignType);
        sbW.append(", state=");
        sbW.append(state);
        sbW.append(", couponCode=");
        sbW.append(str4);
        sbW.append(", ctaLink=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", ctaText=", str6, ", logoImage=");
        sbW.append(image);
        sbW.append(", logoText=");
        sbW.append(str7);
        sbW.append(", overlayImage=");
        sbW.append(image2);
        sbW.append(", backgroundImage=");
        sbW.append(image3);
        sbW.append(", rewardCampaignId=");
        return androidx.camera.camera2.internal.l.v(sbW, str8, ")");
    }
}
