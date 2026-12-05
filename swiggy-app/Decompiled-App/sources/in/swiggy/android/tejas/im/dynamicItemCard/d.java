package in.swiggy.android.tejas.im.dynamicItemCard;

import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements e {

    @NotNull
    private final GridMediaSection section;

    public d(GridMediaSection gridMediaSection) {
        this.section = gridMediaSection;
    }

    public final GridMediaSection a() {
        return this.section;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.section, ((d) obj).section);
    }

    public final int hashCode() {
        return this.section.hashCode();
    }

    public final String toString() {
        return "MediaInfoWidgetCollection(section=" + this.section + ")";
    }
}
