package in.swiggy.android.tejas.commons.feature;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/d;", "", "", "listingDescription", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "movThreshold", "Ljava/lang/Integer;", "getMovThreshold", "()Ljava/lang/Integer;", "", "superOffer", "Ljava/lang/Boolean;", "getSuperOffer", "()Ljava/lang/Boolean;", "", "Lin/swiggy/android/instamart_base/product/OfferHighlights;", "offerHighlights", "Ljava/util/List;", "b", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("listingDescription")
    private final String listingDescription;

    @SerializedName("movThreshold")
    private final Integer movThreshold;

    @SerializedName("offerHighlights")
    private final List<OfferHighlights> offerHighlights;

    @SerializedName("superOffer")
    private final Boolean superOffer;

    public /* synthetic */ d(String str, Boolean bool, List list, int i2) {
        this((i2 & 1) != 0 ? null : str, (Integer) null, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : list);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getListingDescription() {
        return this.listingDescription;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getOfferHighlights() {
        return this.offerHighlights;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.listingDescription, dVar.listingDescription) && Intrinsics.e(this.movThreshold, dVar.movThreshold) && Intrinsics.e(this.superOffer, dVar.superOffer) && Intrinsics.e(this.offerHighlights, dVar.offerHighlights);
    }

    public final int hashCode() {
        String str = this.listingDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.movThreshold;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.superOffer;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<OfferHighlights> list = this.offerHighlights;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.listingDescription;
        Integer num = this.movThreshold;
        Boolean bool = this.superOffer;
        List<OfferHighlights> list = this.offerHighlights;
        StringBuilder sbM = k.m("OfferInfo(listingDescription=", str, ", movThreshold=", ", superOffer=", num);
        sbM.append(bool);
        sbM.append(", offerHighlights=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d() {
        this((String) null, (Boolean) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), 15);
    }

    public d(String str, Integer num, Boolean bool, List list) {
        this.listingDescription = str;
        this.movThreshold = num;
        this.superOffer = bool;
        this.offerHighlights = list;
    }
}
