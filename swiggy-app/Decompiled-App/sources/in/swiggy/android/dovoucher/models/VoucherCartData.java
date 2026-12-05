package in.swiggy.android.dovoucher.models;

import androidx.activity.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/dovoucher/models/VoucherCartData;", "", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/dovoucher/models/VoucherItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dineout-api"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class VoucherCartData {

    @NotNull
    private final List<VoucherItem> items;

    public VoucherCartData(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoucherCartData copy$default(VoucherCartData voucherCartData, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = voucherCartData.items;
        }
        return voucherCartData.copy(list);
    }

    @NotNull
    public final List<VoucherItem> component1() {
        return this.items;
    }

    @NotNull
    public final VoucherCartData copy(@NotNull List<VoucherItem> items) {
        items.getClass();
        return new VoucherCartData(items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VoucherCartData) && Intrinsics.e(this.items, ((VoucherCartData) other).items);
    }

    @NotNull
    public final List<VoucherItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return a.k("VoucherCartData(items=", ")", this.items);
    }

    public VoucherCartData(@NotNull List<VoucherItem> list) {
        list.getClass();
        this.items = list;
    }

    public VoucherCartData() {
        this(null, 1, null);
    }
}
