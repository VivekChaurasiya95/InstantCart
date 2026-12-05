package in.swiggy.android.compose.screen.host;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class vh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35815a;
    public final Map b;

    public vh(List list, Map map) {
        list.getClass();
        this.f35815a = list;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh)) {
            return false;
        }
        vh vhVar = (vh) obj;
        return Intrinsics.e(this.f35815a, vhVar.f35815a) && this.b.equals(vhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35815a.hashCode() * 31);
    }

    public final String toString() {
        return "StickySlotSnapshot(activeSlots=" + this.f35815a + ", scaleByIndex=" + this.b + ")";
    }
}
