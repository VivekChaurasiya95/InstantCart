package in.swiggy.android.tejas.feature.crosssell.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/crosssell/model/a;", "", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "Ljava/lang/String;", "getRestaurantId", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/crosssell/model/b;", "crossSellRequestItems", "Ljava/util/List;", "getCrossSellRequestItems", "()Ljava/util/List;", CollectionLinkProcessor.THEME, "getTheme", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    @NotNull
    private final List<b> crossSellRequestItems;

    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    @NotNull
    private final String restaurantId;

    @SerializedName(CollectionLinkProcessor.THEME)
    private final String theme;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.restaurantId, aVar.restaurantId) && Intrinsics.e(this.crossSellRequestItems, aVar.crossSellRequestItems) && Intrinsics.e(this.theme, aVar.theme);
    }

    public final int hashCode() {
        int iD = l.d(this.restaurantId.hashCode() * 31, 31, this.crossSellRequestItems);
        String str = this.theme;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.restaurantId;
        List<b> list = this.crossSellRequestItems;
        return l.v(a1.q("CrossSellRequestBody(restaurantId=", str, ", crossSellRequestItems=", list, ", theme="), this.theme, ")");
    }
}
