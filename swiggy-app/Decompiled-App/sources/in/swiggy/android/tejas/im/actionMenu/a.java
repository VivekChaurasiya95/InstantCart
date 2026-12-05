package in.swiggy.android.tejas.im.actionMenu;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomeConfig {

    @NotNull
    private final List<ActionMenuItemEntity> items;

    /* JADX WARN: Multi-variable type inference failed */
    public a(ArrayList arrayList) {
        super((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        this.items = arrayList;
    }

    public final List b() {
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
        return androidx.activity.a.k("ActionMenuConfig(items=", ")", this.items);
    }
}
