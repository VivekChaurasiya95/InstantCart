package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f78174a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f78175c;

    public b(List list, int i2, g gVar) {
        list.getClass();
        this.f78174a = list;
        this.b = i2;
        this.f78175c = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f78174a, bVar.f78174a) && this.b == bVar.b && this.f78175c.equals(bVar.f78175c);
    }

    public final int hashCode() {
        return this.f78175c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, this.f78174a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "SearchSuggestionItemNewBackground(gradientColors=" + this.f78174a + ", cornerRadiusDp=" + this.b + ", padding=" + this.f78175c + ")";
    }
}
