package in.swiggy.android.widget.background.layout.compose.kit;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f69013a;
    public final BackgroundLayoutGradientOrientation b;

    public b(ArrayList arrayList, BackgroundLayoutGradientOrientation backgroundLayoutGradientOrientation) {
        backgroundLayoutGradientOrientation.getClass();
        this.f69013a = arrayList;
        this.b = backgroundLayoutGradientOrientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f69013a.equals(bVar.f69013a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f69013a.hashCode() * 31);
    }

    public final String toString() {
        return "LinearGradient(colors=" + this.f69013a + ", orientation=" + this.b + ")";
    }
}
