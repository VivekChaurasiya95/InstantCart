package in.swiggy.android.tejas.commons.oldapi.models.menu;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final LayoutStyleType type;

    public c(LayoutStyleType layoutStyleType) {
        layoutStyleType.getClass();
        this.type = layoutStyleType;
    }

    public final LayoutStyleType a() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.type == ((c) obj).type;
    }

    public final int hashCode() {
        return this.type.hashCode();
    }

    public final String toString() {
        return "LayoutStyle(type=" + this.type + ")";
    }
}
