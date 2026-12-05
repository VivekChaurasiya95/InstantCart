package in.swiggy.android.tejas.feature.menu.reorder.model;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final List<MenuItemV2Entity> dishes;

    public a(List list) {
        list.getClass();
        this.dishes = list;
    }

    public final List a() {
        return this.dishes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.dishes, ((a) obj).dishes);
    }

    public final int hashCode() {
        return this.dishes.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("MenuReorder(dishes=", ")", this.dishes);
    }

    public a() {
        this(EmptyList.f87280a);
    }
}
