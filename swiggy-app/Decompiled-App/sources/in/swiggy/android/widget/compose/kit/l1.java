package in.swiggy.android.widget.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69925a;
    public final List b;

    public l1(String str, List list) {
        list.getClass();
        this.f69925a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return this.f69925a.equals(l1Var.f69925a) && Intrinsics.e(this.b, l1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f69925a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("ExpandResultCollection(ctaSlotId=", this.f69925a, ", entities=", this.b, ")");
    }
}
