package in.swiggy.android.tejas.superV2.collection;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/superV2/collection/h;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "", "iconUpgrade", "Ljava/lang/Boolean;", "getIconUpgrade", "()Ljava/lang/Boolean;", "", "lineItems", "Ljava/util/List;", "getLineItems", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("Is_upgrade_icon_required")
    private final Boolean iconUpgrade;

    @SerializedName("line_items")
    private final List<String> lineItems;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public h(String str, Boolean bool, ArrayList arrayList, CTA cta) {
        this.title = str;
        this.iconUpgrade = bool;
        this.lineItems = arrayList;
        this.cta = cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.title, hVar.title) && Intrinsics.e(this.iconUpgrade, hVar.iconUpgrade) && Intrinsics.e(this.lineItems, hVar.lineItems) && Intrinsics.e(this.cta, hVar.cta);
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.iconUpgrade;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list = this.lineItems;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode3 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        return "SuperV2MastHeadUpgradeComments(title=" + this.title + ", iconUpgrade=" + this.iconUpgrade + ", lineItems=" + this.lineItems + ", cta=" + this.cta + ")";
    }

    public h() {
        this(null, null, null, null);
    }
}
