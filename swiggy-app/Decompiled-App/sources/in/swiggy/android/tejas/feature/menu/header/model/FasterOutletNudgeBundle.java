package in.swiggy.android.tejas.feature.menu.header.model;

import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/header/model/FasterOutletNudgeBundle;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "restaurant", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "b", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "Lin/swiggy/android/tejas/commons/feature/menu/header/model/FasterOutletBanner;", "fasterOutletBanner", "Lin/swiggy/android/tejas/commons/feature/menu/header/model/FasterOutletBanner;", "a", "()Lin/swiggy/android/tejas/commons/feature/menu/header/model/FasterOutletBanner;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FasterOutletNudgeBundle implements Serializable {

    @NotNull
    private final FasterOutletBanner fasterOutletBanner;

    @NotNull
    private final Restaurant restaurant;

    public FasterOutletNudgeBundle(Restaurant restaurant, FasterOutletBanner fasterOutletBanner) {
        restaurant.getClass();
        fasterOutletBanner.getClass();
        this.restaurant = restaurant;
        this.fasterOutletBanner = fasterOutletBanner;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FasterOutletBanner getFasterOutletBanner() {
        return this.fasterOutletBanner;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FasterOutletNudgeBundle)) {
            return false;
        }
        FasterOutletNudgeBundle fasterOutletNudgeBundle = (FasterOutletNudgeBundle) obj;
        return Intrinsics.e(this.restaurant, fasterOutletNudgeBundle.restaurant) && Intrinsics.e(this.fasterOutletBanner, fasterOutletNudgeBundle.fasterOutletBanner);
    }

    public final int hashCode() {
        return this.fasterOutletBanner.hashCode() + (this.restaurant.hashCode() * 31);
    }

    public final String toString() {
        return "FasterOutletNudgeBundle(restaurant=" + this.restaurant + ", fasterOutletBanner=" + this.fasterOutletBanner + ")";
    }
}
