package in.swiggy.android.tejas.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.referral.model.Items;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/f;", "", "", "heading", "Ljava/lang/String;", "getHeading", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/Items;", "itemsList", "Ljava/util/List;", "getItemsList", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("heading")
    private final String heading;

    @SerializedName("items_list")
    private final List<Items> itemsList;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.heading, fVar.heading) && Intrinsics.e(this.itemsList, fVar.itemsList);
    }

    public final int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Items> list = this.itemsList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return androidx.activity.a.j("Faq(heading=", this.heading, ", itemsList=", this.itemsList, ")");
    }
}
