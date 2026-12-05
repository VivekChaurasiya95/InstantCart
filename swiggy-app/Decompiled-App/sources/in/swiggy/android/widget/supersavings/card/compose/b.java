package in.swiggy.android.widget.supersavings.card.compose;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78781a;
    public final ArrayList b;

    public b(String str, ArrayList arrayList) {
        str.getClass();
        this.f78781a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f78781a, bVar.f78781a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f78781a.hashCode() * 31);
    }

    public final String toString() {
        return "SuperSavingsBreakUpData(backgroundColor=" + this.f78781a + ", items=" + this.b + ")";
    }
}
