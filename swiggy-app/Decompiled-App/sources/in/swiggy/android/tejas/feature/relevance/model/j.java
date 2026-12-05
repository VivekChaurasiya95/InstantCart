package in.swiggy.android.tejas.feature.relevance.model;

import androidx.camera.camera2.internal.l;
import com.appsflyer.AppsFlyerProperties;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/relevance/model/j;", "", "", "requestId", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "marketPlaceId", "getMarketPlaceId", "marketplaceCategory", "getMarketplaceCategory", SubscriptionPurchaseResolver.QUERY_PARAM_BL, "getMarketplaceBusinessLine", AppsFlyerProperties.CHANNEL, "getChannel", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName(AppsFlyerProperties.CHANNEL)
    @NotNull
    private final String channel;

    @SerializedName("marketplace_id")
    @NotNull
    private final String marketPlaceId;

    @SerializedName("marketplace_business_line")
    @NotNull
    private final String marketplaceBusinessLine;

    @SerializedName("marketplace_category")
    @NotNull
    private final String marketplaceCategory;

    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)
    @NotNull
    private final String requestId;

    public j(String str) {
        str.getClass();
        this.requestId = str;
        this.marketPlaceId = "1";
        this.marketplaceCategory = "CATEGORY_FOOD";
        this.marketplaceBusinessLine = "BUSINESS_LINE_REGULAR";
        this.channel = "CHANNEL_SWIGGY";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.requestId, jVar.requestId) && Intrinsics.e(this.marketPlaceId, jVar.marketPlaceId) && Intrinsics.e(this.marketplaceCategory, jVar.marketplaceCategory) && Intrinsics.e(this.marketplaceBusinessLine, jVar.marketplaceBusinessLine) && Intrinsics.e(this.channel, jVar.channel);
    }

    public final int hashCode() {
        return this.channel.hashCode() + w.b(w.b(w.b(this.requestId.hashCode() * 31, 31, this.marketPlaceId), 31, this.marketplaceCategory), 31, this.marketplaceBusinessLine);
    }

    public final String toString() {
        String str = this.requestId;
        String str2 = this.marketPlaceId;
        String str3 = this.marketplaceCategory;
        String str4 = this.marketplaceBusinessLine;
        String str5 = this.channel;
        StringBuilder sbW = w.w("NudgeOfferRequestCtx(requestId=", str, ", marketPlaceId=", str2, ", marketplaceCategory=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", marketplaceBusinessLine=", str4, ", channel=");
        return l.v(sbW, str5, ")");
    }
}
