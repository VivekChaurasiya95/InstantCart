package in.swiggy.android.overlay.data;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61251a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f61252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f61253d;

    public a(String str, long j2, List list, Object obj) {
        this.f61251a = str;
        this.b = j2;
        this.f61252c = list;
        this.f61253d = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61251a.equals(aVar.f61251a) && this.b == aVar.b && Intrinsics.e(this.f61252c, aVar.f61252c) && Intrinsics.e(this.f61253d, aVar.f61253d);
    }

    public final int hashCode() {
        int iC = l.c(this.f61251a.hashCode() * 31, 31, this.b);
        List list = this.f61252c;
        int iHashCode = (iC + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.f61253d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "OverlayEventInfo(eventName=", this.f61251a, ", timestamp=");
        sbO.append(", screenIndex=");
        sbO.append(this.f61252c);
        sbO.append(", data=");
        sbO.append(this.f61253d);
        sbO.append(")");
        return sbO.toString();
    }
}
