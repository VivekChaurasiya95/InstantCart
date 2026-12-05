package in.swiggy.android.tejas.im.pdp.data;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.instamart_base.product.OfferPanel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/im/pdp/data/b;", "", "", "Lin/swiggy/android/instamart_base/product/OfferPanel;", "offerPanels", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("offerPanels")
    @NotNull
    private final List<OfferPanel> offerPanels;

    public b(ArrayList arrayList) {
        this.offerPanels = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getOfferPanels() {
        return this.offerPanels;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.offerPanels, ((b) obj).offerPanels);
    }

    public final int hashCode() {
        return this.offerPanels.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("ImOfferData(offerPanels=", ")", this.offerPanels);
    }
}
