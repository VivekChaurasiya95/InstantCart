package in.swiggy.android.tejas.feature.order.history.model;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final ArrayList<a> actions;

    @NotNull
    private final h deliveryRating;

    @NotNull
    private final h foodRatingInfo;
    private final boolean isOrderActive;

    @NotNull
    private final String orderItemsFormatted;

    @NotNull
    private final String orderTimeFormatted;

    @NotNull
    private final String orderTotalFormatted;

    public f(String str, String str2, String str3, boolean z, h hVar, h hVar2, ArrayList arrayList) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.orderTotalFormatted = str;
        this.orderItemsFormatted = str2;
        this.orderTimeFormatted = str3;
        this.isOrderActive = z;
        this.foodRatingInfo = hVar;
        this.deliveryRating = hVar2;
        this.actions = arrayList;
    }

    public final ArrayList a() {
        return this.actions;
    }

    public final String b() {
        return this.orderItemsFormatted;
    }

    public final String c() {
        return this.orderTimeFormatted;
    }

    public final String d() {
        return this.orderTotalFormatted;
    }

    public final boolean e() {
        return this.deliveryRating.b() && this.deliveryRating.a() == 0;
    }

    public final boolean f() {
        return this.deliveryRating.b() && this.deliveryRating.a() > 0;
    }

    public final boolean g() {
        return this.isOrderActive;
    }

    public final boolean h() {
        return this.foodRatingInfo.b() && this.foodRatingInfo.a() == 0;
    }

    public final boolean i() {
        return this.foodRatingInfo.b() && this.foodRatingInfo.a() > 0;
    }
}
