package in.swiggy.android.tejas.feature.menu.carousel.model;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final List<b> items;

    public a(List list) {
        list.getClass();
        this.items = list;
    }

    public final List a() {
        return this.items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.items, ((a) obj).items);
    }

    public final int hashCode() {
        return this.items.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("MenuCarousel(items=", ")", this.items);
    }

    public a() {
        this(EmptyList.f87280a);
    }
}
