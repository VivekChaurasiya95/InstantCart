package in.swiggy.android.tejas.im.dynamicItemCard;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements e {

    @NotNull
    private final in.swiggy.android.tejas.commons.instamart.grid.models.a section;

    public b(in.swiggy.android.tejas.commons.instamart.grid.models.a aVar) {
        this.section = aVar;
    }

    public final in.swiggy.android.tejas.commons.instamart.grid.models.a a() {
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
        return "InstamartItemCollection(section=" + this.section + ")";
    }
}
