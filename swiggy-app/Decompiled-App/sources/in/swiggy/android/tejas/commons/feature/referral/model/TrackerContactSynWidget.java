package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009d\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020\u0007HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00066"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/TrackerContactSynWidget;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", "claimedRewards", "claimedRewardsText", "activeOffers", "", "activeOffersText", "totalReferrals", "totalReferralsText", "successfulReferrals", "successfulReferralsText", "backgroundImage", "headerImage", "appLogo", "totalRewardsBackgroundImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getClaimedRewards", "getClaimedRewardsText", "getActiveOffers", "()I", "getActiveOffersText", "getTotalReferrals", "getTotalReferralsText", "getSuccessfulReferrals", "getSuccessfulReferralsText", "getBackgroundImage", "getHeaderImage", "getAppLogo", "getTotalRewardsBackgroundImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TrackerContactSynWidget extends ContactSynWidget {

    @SerializedName("active_offers")
    private final int activeOffers;

    @SerializedName("active_offers_text")
    private final String activeOffersText;

    @SerializedName("app_logo_image")
    private final String appLogo;

    @SerializedName("background_image")
    private final String backgroundImage;

    @SerializedName("claimed_rewards")
    private final String claimedRewards;

    @SerializedName("claimed_rewards_text")
    private final String claimedRewardsText;

    @SerializedName("header_image")
    private final String headerImage;

    @SerializedName("successful_referrals")
    private final int successfulReferrals;

    @SerializedName("successful_referrals_text")
    private final String successfulReferralsText;

    @SerializedName("total_referrals")
    private final int totalReferrals;

    @SerializedName("total_referrals_text")
    private final String totalReferralsText;

    @SerializedName("total_rewards_background_image")
    private final String totalRewardsBackgroundImage;

    @SerializedName("type")
    @NotNull
    private final String type;

    public /* synthetic */ TrackerContactSynWidget(String str, String str2, String str3, int i2, String str4, int i3, String str5, int i4, String str6, String str7, String str8, String str9, String str10, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? ContactSynWidget.TRACKER : str, (i5 & 2) != 0 ? null : str2, (i5 & 4) != 0 ? null : str3, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? null : str4, (i5 & 32) != 0 ? 0 : i3, (i5 & 64) != 0 ? null : str5, (i5 & 128) == 0 ? i4 : 0, (i5 & 256) != 0 ? null : str6, (i5 & 512) != 0 ? null : str7, (i5 & 1024) != 0 ? null : str8, (i5 & Barcode.FORMAT_PDF417) != 0 ? null : str9, (i5 & 4096) != 0 ? null : str10);
    }

    public static /* synthetic */ TrackerContactSynWidget copy$default(TrackerContactSynWidget trackerContactSynWidget, String str, String str2, String str3, int i2, String str4, int i3, String str5, int i4, String str6, String str7, String str8, String str9, String str10, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = trackerContactSynWidget.type;
        }
        return trackerContactSynWidget.copy(str, (i5 & 2) != 0 ? trackerContactSynWidget.claimedRewards : str2, (i5 & 4) != 0 ? trackerContactSynWidget.claimedRewardsText : str3, (i5 & 8) != 0 ? trackerContactSynWidget.activeOffers : i2, (i5 & 16) != 0 ? trackerContactSynWidget.activeOffersText : str4, (i5 & 32) != 0 ? trackerContactSynWidget.totalReferrals : i3, (i5 & 64) != 0 ? trackerContactSynWidget.totalReferralsText : str5, (i5 & 128) != 0 ? trackerContactSynWidget.successfulReferrals : i4, (i5 & 256) != 0 ? trackerContactSynWidget.successfulReferralsText : str6, (i5 & 512) != 0 ? trackerContactSynWidget.backgroundImage : str7, (i5 & 1024) != 0 ? trackerContactSynWidget.headerImage : str8, (i5 & Barcode.FORMAT_PDF417) != 0 ? trackerContactSynWidget.appLogo : str9, (i5 & 4096) != 0 ? trackerContactSynWidget.totalRewardsBackgroundImage : str10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAppLogo() {
        return this.appLogo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTotalRewardsBackgroundImage() {
        return this.totalRewardsBackgroundImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClaimedRewards() {
        return this.claimedRewards;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClaimedRewardsText() {
        return this.claimedRewardsText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getActiveOffers() {
        return this.activeOffers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActiveOffersText() {
        return this.activeOffersText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotalReferrals() {
        return this.totalReferrals;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTotalReferralsText() {
        return this.totalReferralsText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSuccessfulReferrals() {
        return this.successfulReferrals;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSuccessfulReferralsText() {
        return this.successfulReferralsText;
    }

    @NotNull
    public final TrackerContactSynWidget copy(@NotNull String type, String claimedRewards, String claimedRewardsText, int activeOffers, String activeOffersText, int totalReferrals, String totalReferralsText, int successfulReferrals, String successfulReferralsText, String backgroundImage, String headerImage, String appLogo, String totalRewardsBackgroundImage) {
        type.getClass();
        return new TrackerContactSynWidget(type, claimedRewards, claimedRewardsText, activeOffers, activeOffersText, totalReferrals, totalReferralsText, successfulReferrals, successfulReferralsText, backgroundImage, headerImage, appLogo, totalRewardsBackgroundImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackerContactSynWidget)) {
            return false;
        }
        TrackerContactSynWidget trackerContactSynWidget = (TrackerContactSynWidget) other;
        return Intrinsics.e(this.type, trackerContactSynWidget.type) && Intrinsics.e(this.claimedRewards, trackerContactSynWidget.claimedRewards) && Intrinsics.e(this.claimedRewardsText, trackerContactSynWidget.claimedRewardsText) && this.activeOffers == trackerContactSynWidget.activeOffers && Intrinsics.e(this.activeOffersText, trackerContactSynWidget.activeOffersText) && this.totalReferrals == trackerContactSynWidget.totalReferrals && Intrinsics.e(this.totalReferralsText, trackerContactSynWidget.totalReferralsText) && this.successfulReferrals == trackerContactSynWidget.successfulReferrals && Intrinsics.e(this.successfulReferralsText, trackerContactSynWidget.successfulReferralsText) && Intrinsics.e(this.backgroundImage, trackerContactSynWidget.backgroundImage) && Intrinsics.e(this.headerImage, trackerContactSynWidget.headerImage) && Intrinsics.e(this.appLogo, trackerContactSynWidget.appLogo) && Intrinsics.e(this.totalRewardsBackgroundImage, trackerContactSynWidget.totalRewardsBackgroundImage);
    }

    public final int getActiveOffers() {
        return this.activeOffers;
    }

    public final String getActiveOffersText() {
        return this.activeOffersText;
    }

    public final String getAppLogo() {
        return this.appLogo;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getClaimedRewards() {
        return this.claimedRewards;
    }

    public final String getClaimedRewardsText() {
        return this.claimedRewardsText;
    }

    public final String getHeaderImage() {
        return this.headerImage;
    }

    public final int getSuccessfulReferrals() {
        return this.successfulReferrals;
    }

    public final String getSuccessfulReferralsText() {
        return this.successfulReferralsText;
    }

    public final int getTotalReferrals() {
        return this.totalReferrals;
    }

    public final String getTotalReferralsText() {
        return this.totalReferralsText;
    }

    public final String getTotalRewardsBackgroundImage() {
        return this.totalRewardsBackgroundImage;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.claimedRewards;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.claimedRewardsText;
        int iB = l.b(this.activeOffers, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.activeOffersText;
        int iB2 = l.b(this.totalReferrals, (iB + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.totalReferralsText;
        int iB3 = l.b(this.successfulReferrals, (iB2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.successfulReferralsText;
        int iHashCode3 = (iB3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.backgroundImage;
        int iHashCode4 = (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.headerImage;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.appLogo;
        int iHashCode6 = (iHashCode5 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.totalRewardsBackgroundImage;
        return iHashCode6 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.claimedRewards;
        String str3 = this.claimedRewardsText;
        int i2 = this.activeOffers;
        String str4 = this.activeOffersText;
        int i3 = this.totalReferrals;
        String str5 = this.totalReferralsText;
        int i4 = this.successfulReferrals;
        String str6 = this.successfulReferralsText;
        String str7 = this.backgroundImage;
        String str8 = this.headerImage;
        String str9 = this.appLogo;
        String str10 = this.totalRewardsBackgroundImage;
        StringBuilder sbW = w.w("TrackerContactSynWidget(type=", str, ", claimedRewards=", str2, ", claimedRewardsText=");
        a.y(sbW, str3, ", activeOffers=", i2, ", activeOffersText=");
        a.y(sbW, str4, ", totalReferrals=", i3, ", totalReferralsText=");
        a.y(sbW, str5, ", successfulReferrals=", i4, ", successfulReferralsText=");
        a.z(sbW, str6, ", backgroundImage=", str7, ", headerImage=");
        a.z(sbW, str8, ", appLogo=", str9, ", totalRewardsBackgroundImage=");
        return l.v(sbW, str10, ")");
    }

    public TrackerContactSynWidget(@NotNull String str, String str2, String str3, int i2, String str4, int i3, String str5, int i4, String str6, String str7, String str8, String str9, String str10) {
        str.getClass();
        this.type = str;
        this.claimedRewards = str2;
        this.claimedRewardsText = str3;
        this.activeOffers = i2;
        this.activeOffersText = str4;
        this.totalReferrals = i3;
        this.totalReferralsText = str5;
        this.successfulReferrals = i4;
        this.successfulReferralsText = str6;
        this.backgroundImage = str7;
        this.headerImage = str8;
        this.appLogo = str9;
        this.totalRewardsBackgroundImage = str10;
    }

    public TrackerContactSynWidget() {
        this(null, null, null, 0, null, 0, null, 0, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }
}
