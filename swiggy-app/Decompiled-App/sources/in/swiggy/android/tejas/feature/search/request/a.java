package in.swiggy.android.tejas.feature.search.request;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/a;", "", "", "Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "marketplaces", "Ljava/util/List;", "getMarketplaces", "()Ljava/util/List;", "", "trackingId", "Ljava/lang/String;", "getTrackingId", "()Ljava/lang/String;", "categoryPage", "getCategoryPage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("categoryPage")
    @NotNull
    private final String categoryPage;

    @SerializedName("marketplaces")
    @NotNull
    private final List<MarketPlace> marketplaces;

    @SerializedName("trackingId")
    @NotNull
    private final String trackingId;

    public a(List list, String str, String str2) {
        list.getClass();
        str.getClass();
        str2.getClass();
        this.marketplaces = list;
        this.trackingId = str;
        this.categoryPage = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.marketplaces, aVar.marketplaces) && Intrinsics.e(this.trackingId, aVar.trackingId) && Intrinsics.e(this.categoryPage, aVar.categoryPage);
    }

    public final int hashCode() {
        return this.categoryPage.hashCode() + w.b(this.marketplaces.hashCode() * 31, 31, this.trackingId);
    }

    public final String toString() {
        List<MarketPlace> list = this.marketplaces;
        String str = this.trackingId;
        return l.v(com.google.android.gms.internal.ads.a.k("PreSearchLayoutSectionRequest(marketplaces=", ", trackingId=", str, list, ", categoryPage="), this.categoryPage, ")");
    }
}
