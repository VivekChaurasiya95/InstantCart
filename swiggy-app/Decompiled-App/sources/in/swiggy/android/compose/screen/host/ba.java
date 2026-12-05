package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f34687a;
    public final boolean b;

    public ba(ArrayList arrayList, boolean z) {
        this.f34687a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba)) {
            return false;
        }
        ba baVar = (ba) obj;
        return this.f34687a.equals(baVar.f34687a) && this.b == baVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f34687a.hashCode() * 31);
    }

    public final String toString() {
        return "MenuComposeEmptyFilterState(selectedFilterTitles=" + this.f34687a + ", isSingleInlineFilter=" + this.b + ")";
    }
}
