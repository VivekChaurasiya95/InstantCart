package in.swiggy.android.widget.instamart.item.component.shoppingList;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f74068a;
    public final List b;

    public b(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f74068a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f74068a, bVar.f74068a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(2500L) + l.d(this.f74068a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "AnimationConfig(borderColors=" + this.f74068a + ", ctaColors=" + this.b + ", duration=2500)";
    }
}
