package in.swiggy.android.dodigitalmenu.model.network;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/dodigitalmenu/model/network/d;", "", "", "Lin/swiggy/android/dodigitalmenu/model/network/b;", "a", "Ljava/util/List;", "()Ljava/util/List;", "orderedItemsData", "", "b", "Ljava/lang/Integer;", "getTotalRecords", "()Ljava/lang/Integer;", "totalRecords", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ordered_items_data")
    private final List<b> orderedItemsData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("total_records")
    private final Integer totalRecords;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getOrderedItemsData() {
        return this.orderedItemsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.orderedItemsData, dVar.orderedItemsData) && Intrinsics.e(this.totalRecords, dVar.totalRecords);
    }

    public final int hashCode() {
        List<b> list = this.orderedItemsData;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.totalRecords;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "DmOrderedItemsData(orderedItemsData=" + this.orderedItemsData + ", totalRecords=" + this.totalRecords + ")";
    }
}
