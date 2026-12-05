package in.swiggy.android.tejas.feature.search.request.suggestions;

import androidx.appcompat.widget.a1;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/suggestions/b;", "", "", "latLng", "Ljava/lang/String;", "getLatLng", "()Ljava/lang/String;", "", "supportedTypes", "Ljava/util/List;", "getSupportedTypes", "()Ljava/util/List;", "trackingId", "getTrackingId", "Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "marketplaces", "getMarketplaces", "categoryPage", "getCategoryPage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("categoryPage")
    private final String categoryPage;

    @SerializedName("latLong")
    @NotNull
    private final String latLng;

    @SerializedName("marketplaces")
    @NotNull
    private final List<MarketPlace> marketplaces;

    @SerializedName("supportedCategories")
    @NotNull
    private final List<String> supportedTypes;

    @SerializedName("trackingId")
    @NotNull
    private final String trackingId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.latLng, bVar.latLng) && Intrinsics.e(this.supportedTypes, bVar.supportedTypes) && Intrinsics.e(this.trackingId, bVar.trackingId) && Intrinsics.e(this.marketplaces, bVar.marketplaces) && Intrinsics.e(this.categoryPage, bVar.categoryPage);
    }

    public final int hashCode() {
        int iD = l.d(w.b(l.d(this.latLng.hashCode() * 31, 31, this.supportedTypes), 31, this.trackingId), 31, this.marketplaces);
        String str = this.categoryPage;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.latLng;
        List<String> list = this.supportedTypes;
        String str2 = this.trackingId;
        List<MarketPlace> list2 = this.marketplaces;
        String str3 = this.categoryPage;
        StringBuilder sbQ = a1.q("SearchSuggestionsRequest(latLng=", str, ", supportedTypes=", list, ", trackingId=");
        androidx.activity.a.A(sbQ, str2, ", marketplaces=", list2, ", categoryPage=");
        return l.v(sbQ, str3, ")");
    }
}
