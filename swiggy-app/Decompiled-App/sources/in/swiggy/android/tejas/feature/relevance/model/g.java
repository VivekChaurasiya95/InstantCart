package in.swiggy.android.tejas.feature.relevance.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/feature/relevance/model/g;", "", "Lin/swiggy/android/tejas/feature/relevance/model/MenuToggleIdentifier;", "bannerIdentifier", "Lin/swiggy/android/tejas/feature/relevance/model/MenuToggleIdentifier;", "getBannerIdentifier", "()Lin/swiggy/android/tejas/feature/relevance/model/MenuToggleIdentifier;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("banner_identifier")
    @NotNull
    private final MenuToggleIdentifier bannerIdentifier;

    public g(MenuToggleIdentifier menuToggleIdentifier) {
        menuToggleIdentifier.getClass();
        this.bannerIdentifier = menuToggleIdentifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.bannerIdentifier == ((g) obj).bannerIdentifier;
    }

    public final int hashCode() {
        return this.bannerIdentifier.hashCode();
    }

    public final String toString() {
        return "MenuToggleRequestBody(bannerIdentifier=" + this.bannerIdentifier + ")";
    }
}
