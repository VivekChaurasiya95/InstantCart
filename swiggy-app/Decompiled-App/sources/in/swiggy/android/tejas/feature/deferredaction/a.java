package in.swiggy.android.tejas.feature.deferredaction;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements d {

    @NotNull
    private final String actionName;

    @NotNull
    private final String mealId;

    public a(String str) {
        str.getClass();
        this.mealId = str;
        this.actionName = "add_meal_to_cart";
    }

    @Override // in.swiggy.android.tejas.feature.deferredaction.d
    public final String a() {
        return this.actionName;
    }

    public final String b() {
        return this.mealId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.mealId, ((a) obj).mealId);
    }

    public final int hashCode() {
        return this.mealId.hashCode();
    }

    public final String toString() {
        return w.D("AddMealToCart(mealId=", this.mealId, ")");
    }
}
