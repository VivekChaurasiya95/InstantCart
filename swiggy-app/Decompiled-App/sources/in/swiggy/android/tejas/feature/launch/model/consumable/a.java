package in.swiggy.android.tejas.feature.launch.model.consumable;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/consumable/a;", "", "", "orderId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "c", "", "Lin/swiggy/android/tejas/feature/launch/model/consumable/b;", "imRatingItems", "Ljava/util/List;", "a", "()Ljava/util/List;", "setImRatingItems", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("order_items")
    @NotNull
    private List<b> imRatingItems;

    @SerializedName("order_id")
    @NotNull
    private final String orderId;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public a(String str, String str2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.orderId = str;
        this.title = str2;
        this.imRatingItems = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getImRatingItems() {
        return this.imRatingItems;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.orderId, aVar.orderId) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.imRatingItems, aVar.imRatingItems);
    }

    public final int hashCode() {
        return this.imRatingItems.hashCode() + w.b(this.orderId.hashCode() * 31, 31, this.title);
    }

    public final String toString() {
        String str = this.orderId;
        String str2 = this.title;
        return a1.m(w.w("ImRatingData(orderId=", str, ", title=", str2, ", imRatingItems="), this.imRatingItems, ")");
    }

    public a() {
        this("", "", new ArrayList());
    }
}
