package in.swiggy.android.dodineoutwidgets.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f46613a;
    public final TagDisplayType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f46614c;

    public b(ArrayList arrayList, TagDisplayType tagDisplayType, long j2) {
        tagDisplayType.getClass();
        this.f46613a = arrayList;
        this.b = tagDisplayType;
        this.f46614c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f46613a.equals(bVar.f46613a) && this.b == bVar.b && this.f46614c == bVar.f46614c;
    }

    public final int hashCode() {
        return Long.hashCode(3000L) + l.c(l.c((this.b.hashCode() + (this.f46613a.hashCode() * 31)) * 31, 31, 0L), 31, this.f46614c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TagGroupUi(items=");
        sb.append(this.f46613a);
        sb.append(", displayType=");
        sb.append(this.b);
        sb.append(", startDelayMs=0, animDurationMs=");
        return w.i(this.f46614c, ", displayIntervalMs=3000)", sb);
    }
}
