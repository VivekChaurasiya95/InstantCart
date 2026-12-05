package in.swiggy.android.widgetitem.dishfirst.kit.actions;

import com.swiggy.presentation.food.v2.DishCollectionType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DishCollectionType f79490a;

    public c(DishCollectionType dishCollectionType) {
        dishCollectionType.getClass();
        this.f79490a = dishCollectionType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f79490a, ((c) obj).f79490a);
    }

    public final int hashCode() {
        return this.f79490a.hashCode();
    }

    public final String toString() {
        return "RVHandleCrossSellAction(dishCollectionType=" + this.f79490a + ")";
    }
}
