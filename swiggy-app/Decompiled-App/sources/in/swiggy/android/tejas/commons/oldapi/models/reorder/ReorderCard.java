package in.swiggy.android.tejas.commons.oldapi.models.reorder;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/reorder/ReorderCard;", "Lin/swiggy/android/tejas/commons/feature/listing/base/BaseCard;", "<init>", "()V", "", "Lin/swiggy/android/tejas/commons/oldapi/models/reorder/a;", "cardData", "Ljava/util/List;", "getCardData", "()Ljava/util/List;", "", "topText", "Ljava/lang/String;", "getTopText", "()Ljava/lang/String;", "subText", "getSubText", "", "showDropDown", "Z", "getShowDropDown", "()Z", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReorderCard extends BaseCard {

    @SerializedName("data")
    private final List<a> cardData;

    @SerializedName("showDropDown")
    private final boolean showDropDown;

    @SerializedName("subtext")
    private final String subText;

    @SerializedName("topText")
    private final String topText;

    @Override // in.swiggy.android.tejas.commons.feature.listing.base.BaseCard
    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
