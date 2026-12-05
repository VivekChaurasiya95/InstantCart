package in.swiggy.android.instamart_base.store.data;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000 \n2\u00020\u0001:\u0002\u000b\fR&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/instamart_base/store/data/h;", "", "", "Lin/swiggy/android/instamart_base/store/data/e;", "a", "Ljava/util/List;", "()Ljava/util/List;", "getCouponLessDiscounts$annotations", "()V", "couponLessDiscounts", "Companion", "in/swiggy/android/instamart_base/store/data/f", "in/swiggy/android/instamart_base/store/data/g", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class h {

    @NotNull
    public static final g Companion = new g();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.instamart_base.product.a(20))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("couponLessDiscounts")
    @NotNull
    private final List<e> couponLessDiscounts;

    public /* synthetic */ h(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.couponLessDiscounts = list;
        } else {
            a2.b(i2, 1, f.f54224a.getDescriptor());
            throw null;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCouponLessDiscounts() {
        return this.couponLessDiscounts;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.couponLessDiscounts, ((h) obj).couponLessDiscounts);
    }

    public final int hashCode() {
        return this.couponLessDiscounts.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("DiscountInfo(couponLessDiscounts=", ")", this.couponLessDiscounts);
    }

    public h(ArrayList arrayList) {
        this.couponLessDiscounts = arrayList;
    }
}
