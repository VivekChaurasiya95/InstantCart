package in.swiggy.android.tejas.feature.order.legacy.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/order/legacy/model/d;", "", "", "mealGroupId", "Ljava/lang/String;", "getMealGroupId", "()Ljava/lang/String;", "setMealGroupId", "(Ljava/lang/String;)V", "", "Lin/swiggy/android/tejas/feature/order/legacy/model/e;", "groupMealItems", "Ljava/util/List;", "getGroupMealItems", "()Ljava/util/List;", "setGroupMealItems", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    @NotNull
    private List<e> groupMealItems;

    @SerializedName("groupId")
    private String mealGroupId;

    public d() {
        ArrayList arrayList = new ArrayList(1);
        this.mealGroupId = null;
        this.groupMealItems = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.mealGroupId, dVar.mealGroupId) && Intrinsics.e(this.groupMealItems, dVar.groupMealItems);
    }

    public final int hashCode() {
        String str = this.mealGroupId;
        return this.groupMealItems.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("OrderDetailsMealGroup(mealGroupId=", this.mealGroupId, ", groupMealItems=", this.groupMealItems, ")");
    }
}
