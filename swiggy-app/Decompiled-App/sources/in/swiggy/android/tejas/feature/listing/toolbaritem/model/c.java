package in.swiggy.android.tejas.feature.listing.toolbaritem.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final List<a> items;

    public c(ArrayList arrayList) {
        this.items = arrayList;
    }

    public final List a() {
        return this.items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.items, ((c) obj).items);
    }

    public final int hashCode() {
        return this.items.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("ToolbarItemList(items=", ")", this.items);
    }
}
