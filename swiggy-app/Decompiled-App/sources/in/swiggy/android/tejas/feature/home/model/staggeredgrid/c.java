package in.swiggy.android.tejas.feature.home.model.staggeredgrid;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final int minimumSelection;

    @NotNull
    private final SelectTypeV2 selectType;

    public c(SelectTypeV2 selectTypeV2, int i2) {
        selectTypeV2.getClass();
        this.selectType = selectTypeV2;
        this.minimumSelection = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.selectType == cVar.selectType && this.minimumSelection == cVar.minimumSelection;
    }

    public final int hashCode() {
        return Integer.hashCode(this.minimumSelection) + (this.selectType.hashCode() * 31);
    }

    public final String toString() {
        return "SelectionConfigData(selectType=" + this.selectType + ", minimumSelection=" + this.minimumSelection + ")";
    }
}
