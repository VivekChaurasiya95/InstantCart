package in.swiggy.android.tejas.im.clustercard.data;

import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends g {

    @NotNull
    private final GridMediaSection section;

    public b(GridMediaSection gridMediaSection) {
        super(0);
        this.section = gridMediaSection;
    }

    public final GridMediaSection a() {
        return this.section;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.section, ((b) obj).section);
    }

    public final int hashCode() {
        return this.section.hashCode();
    }

    public final String toString() {
        return "DynamicWidget(section=" + this.section + ")";
    }
}
