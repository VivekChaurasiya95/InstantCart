package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/MediaReferralData;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", PaymentConstants.URL, "mediaType", "thumbnail", PaymentConstants.Category.CONFIG, "Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralConfig;", "cta", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralMediaCta;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralConfig;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getUrl", "getMediaType", "getThumbnail", "getConfig", "()Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralConfig;", "getCta", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MediaReferralData extends ContactSynWidget {

    @SerializedName(PaymentConstants.Category.CONFIG)
    @NotNull
    private final ReferralConfig config;

    @SerializedName("cta")
    private final List<ReferralMediaCta> cta;

    @SerializedName("media_type")
    @NotNull
    private final String mediaType;

    @SerializedName("thumbnail")
    private final String thumbnail;

    @SerializedName("type")
    @NotNull
    private final String type;

    @SerializedName(PaymentConstants.URL)
    @NotNull
    private final String url;

    public MediaReferralData(@NotNull String str, @NotNull String str2, @NotNull String str3, String str4, @NotNull ReferralConfig referralConfig, List<ReferralMediaCta> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        referralConfig.getClass();
        this.type = str;
        this.url = str2;
        this.mediaType = str3;
        this.thumbnail = str4;
        this.config = referralConfig;
        this.cta = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaReferralData copy$default(MediaReferralData mediaReferralData, String str, String str2, String str3, String str4, ReferralConfig referralConfig, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaReferralData.type;
        }
        if ((i2 & 2) != 0) {
            str2 = mediaReferralData.url;
        }
        if ((i2 & 4) != 0) {
            str3 = mediaReferralData.mediaType;
        }
        if ((i2 & 8) != 0) {
            str4 = mediaReferralData.thumbnail;
        }
        if ((i2 & 16) != 0) {
            referralConfig = mediaReferralData.config;
        }
        if ((i2 & 32) != 0) {
            list = mediaReferralData.cta;
        }
        ReferralConfig referralConfig2 = referralConfig;
        List list2 = list;
        return mediaReferralData.copy(str, str2, str3, str4, referralConfig2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ReferralConfig getConfig() {
        return this.config;
    }

    public final List<ReferralMediaCta> component6() {
        return this.cta;
    }

    @NotNull
    public final MediaReferralData copy(@NotNull String type, @NotNull String url, @NotNull String mediaType, String thumbnail, @NotNull ReferralConfig config, List<ReferralMediaCta> cta) {
        type.getClass();
        url.getClass();
        mediaType.getClass();
        config.getClass();
        return new MediaReferralData(type, url, mediaType, thumbnail, config, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaReferralData)) {
            return false;
        }
        MediaReferralData mediaReferralData = (MediaReferralData) other;
        return Intrinsics.e(this.type, mediaReferralData.type) && Intrinsics.e(this.url, mediaReferralData.url) && Intrinsics.e(this.mediaType, mediaReferralData.mediaType) && Intrinsics.e(this.thumbnail, mediaReferralData.thumbnail) && Intrinsics.e(this.config, mediaReferralData.config) && Intrinsics.e(this.cta, mediaReferralData.cta);
    }

    @NotNull
    public final ReferralConfig getConfig() {
        return this.config;
    }

    public final List<ReferralMediaCta> getCta() {
        return this.cta;
    }

    @NotNull
    public final String getMediaType() {
        return this.mediaType;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iB = w.b(w.b(this.type.hashCode() * 31, 31, this.url), 31, this.mediaType);
        String str = this.thumbnail;
        int iHashCode = (this.config.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        List<ReferralMediaCta> list = this.cta;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.url;
        String str3 = this.mediaType;
        String str4 = this.thumbnail;
        ReferralConfig referralConfig = this.config;
        List<ReferralMediaCta> list = this.cta;
        StringBuilder sbW = w.w("MediaReferralData(type=", str, ", url=", str2, ", mediaType=");
        a.z(sbW, str3, ", thumbnail=", str4, ", config=");
        sbW.append(referralConfig);
        sbW.append(", cta=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ MediaReferralData(String str, String str2, String str3, String str4, ReferralConfig referralConfig, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContactSynWidget.MEDIA : str, str2, str3, str4, referralConfig, list);
    }
}
