package in.swiggy.android.tejas.feature.search.request.suggestions;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/suggestions/a;", "", "", "query", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "trackingId", "getTrackingId", "", "Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "marketplaces", "Ljava/util/List;", "getMarketplaces", "()Ljava/util/List;", "categoryPage", "getCategoryPage", "flowType", "getFlowType", "source", "getSource", "autoSuggestLimit", "getAutoSuggestLimit", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("autoSuggestLimit")
    private final String autoSuggestLimit;

    @SerializedName("categoryPage")
    @NotNull
    private final String categoryPage;

    @SerializedName("flowType")
    private final String flowType;

    @SerializedName("marketplaces")
    @NotNull
    private final List<MarketPlace> marketplaces;

    @SerializedName("query")
    @NotNull
    private final String query;

    @SerializedName("source")
    private final String source;

    @SerializedName("trackingId")
    @NotNull
    private final String trackingId;

    public a(String str, String str2, String str3, String str4, String str5, String str6, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        this.query = str;
        this.trackingId = str2;
        this.marketplaces = list;
        this.categoryPage = str3;
        this.flowType = str4;
        this.source = str5;
        this.autoSuggestLimit = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.query, aVar.query) && Intrinsics.e(this.trackingId, aVar.trackingId) && Intrinsics.e(this.marketplaces, aVar.marketplaces) && Intrinsics.e(this.categoryPage, aVar.categoryPage) && Intrinsics.e(this.flowType, aVar.flowType) && Intrinsics.e(this.source, aVar.source) && Intrinsics.e(this.autoSuggestLimit, aVar.autoSuggestLimit);
    }

    public final int hashCode() {
        int iB = w.b(l.d(w.b(this.query.hashCode() * 31, 31, this.trackingId), 31, this.marketplaces), 31, this.categoryPage);
        String str = this.flowType;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.source;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.autoSuggestLimit;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.query;
        String str2 = this.trackingId;
        List<MarketPlace> list = this.marketplaces;
        String str3 = this.categoryPage;
        String str4 = this.flowType;
        String str5 = this.source;
        String str6 = this.autoSuggestLimit;
        StringBuilder sbW = w.w("SearchSuggestionsPLRequest(query=", str, ", trackingId=", str2, ", marketplaces=");
        androidx.activity.a.B(sbW, list, ", categoryPage=", str3, ", flowType=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", source=", str5, ", autoSuggestLimit=");
        return l.v(sbW, str6, ")");
    }
}
