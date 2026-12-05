package in.swiggy.android.tejas.feature.relevance.model;

import com.google.gson.annotations.SerializedName;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/feature/relevance/model/k;", "", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "Ljava/lang/String;", "getRestaurantId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/relevance/model/a;", "cartTotal", "Lin/swiggy/android/tejas/feature/relevance/model/a;", "getCartTotal", "()Lin/swiggy/android/tejas/feature/relevance/model/a;", "Lin/swiggy/android/tejas/feature/relevance/model/c;", "egregiousCartRequestBody", "Lin/swiggy/android/tejas/feature/relevance/model/c;", "getEgregiousCartRequestBody", "()Lin/swiggy/android/tejas/feature/relevance/model/c;", "Lcom/swiggy/presentation/food/v2/PageType;", "pageType", "Lcom/swiggy/presentation/food/v2/PageType;", "getPageType", "()Lcom/swiggy/presentation/food/v2/PageType;", "recommendedCarts", "getRecommendedCarts", "source", "getSource", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "getFlowContext", "()Lin/swiggy/android/tejas/feature/menu/FlowContext;", CollectionLinkProcessor.THEME, "getTheme", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("cartTotal")
    private final a cartTotal;

    @SerializedName("menuItemCartUpdateRequest")
    private final c egregiousCartRequestBody;

    @SerializedName("flowContext")
    private final FlowContext flowContext;

    @SerializedName("sourcePageType")
    private final PageType pageType;

    @SerializedName("baseCart")
    private final String recommendedCarts;

    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    @NotNull
    private final String restaurantId;

    @SerializedName("source")
    private final String source;

    @SerializedName(CollectionLinkProcessor.THEME)
    private final String theme;

    public k(String str, a aVar, c cVar, PageType pageType, String str2, FlowContext flowContext, String str3, int i2) {
        aVar = (i2 & 2) != 0 ? null : aVar;
        cVar = (i2 & 4) != 0 ? null : cVar;
        pageType = (i2 & 8) != 0 ? null : pageType;
        str2 = (i2 & 32) != 0 ? null : str2;
        flowContext = (i2 & 64) != 0 ? null : flowContext;
        str3 = (i2 & 128) != 0 ? null : str3;
        str.getClass();
        this.restaurantId = str;
        this.cartTotal = aVar;
        this.egregiousCartRequestBody = cVar;
        this.pageType = pageType;
        this.recommendedCarts = null;
        this.source = str2;
        this.flowContext = flowContext;
        this.theme = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.restaurantId, kVar.restaurantId) && Intrinsics.e(this.cartTotal, kVar.cartTotal) && Intrinsics.e(this.egregiousCartRequestBody, kVar.egregiousCartRequestBody) && Intrinsics.e(this.pageType, kVar.pageType) && Intrinsics.e(this.recommendedCarts, kVar.recommendedCarts) && Intrinsics.e(this.source, kVar.source) && Intrinsics.e(this.flowContext, kVar.flowContext) && Intrinsics.e(this.theme, kVar.theme);
    }

    public final int hashCode() {
        int iHashCode = this.restaurantId.hashCode() * 31;
        a aVar = this.cartTotal;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        c cVar = this.egregiousCartRequestBody;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        PageType pageType = this.pageType;
        int iHashCode4 = (iHashCode3 + (pageType == null ? 0 : pageType.hashCode())) * 31;
        String str = this.recommendedCarts;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.source;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FlowContext flowContext = this.flowContext;
        int iHashCode7 = (iHashCode6 + (flowContext == null ? 0 : flowContext.hashCode())) * 31;
        String str3 = this.theme;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.restaurantId;
        a aVar = this.cartTotal;
        c cVar = this.egregiousCartRequestBody;
        PageType pageType = this.pageType;
        String str2 = this.recommendedCarts;
        String str3 = this.source;
        FlowContext flowContext = this.flowContext;
        String str4 = this.theme;
        StringBuilder sb = new StringBuilder("SimilarRestaurantsRequestBody(restaurantId=");
        sb.append(str);
        sb.append(", cartTotal=");
        sb.append(aVar);
        sb.append(", egregiousCartRequestBody=");
        sb.append(cVar);
        sb.append(", pageType=");
        sb.append(pageType);
        sb.append(", recommendedCarts=");
        androidx.compose.ui.unit.a.z(sb, str2, ", source=", str3, ", flowContext=");
        sb.append(flowContext);
        sb.append(", theme=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }
}
