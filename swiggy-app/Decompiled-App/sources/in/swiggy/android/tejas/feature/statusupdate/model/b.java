package in.swiggy.android.tejas.feature.statusupdate.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/statusupdate/model/b;", "", "<init>", "()V", "", "Lin/swiggy/android/tejas/feature/timeline/model/DashItem;", "itemList", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "b", "(Ljava/util/List;)V", "", "cartConfirmationRequired", "Z", "getCartConfirmationRequired", "()Z", "a", "(Z)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    @SerializedName("cartConfirmationRequired")
    private boolean cartConfirmationRequired;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private List<DashItem> itemList;

    public final void a() {
        this.cartConfirmationRequired = false;
    }

    public final void b(List list) {
        this.itemList = list;
    }
}
