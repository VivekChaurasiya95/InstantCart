package in.swiggy.android.widget.compact.item.compose.factory;

import in.swiggy.android.widget.compose.kit.h0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f69656a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f69657c;

    public a(h0 h0Var, Function0 function0) {
        f fVar = new f();
        this.f69656a = h0Var;
        this.b = function0;
        this.f69657c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f69656a == aVar.f69656a && this.b.equals(aVar.b) && this.f69657c.equals(aVar.f69657c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(175) + androidx.activity.a.e(this.b, this.f69656a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "CompactItemChildSlot(itemSlot=" + this.f69656a + ", directContext=" + this.b + ", measurement=" + this.f69657c + ")";
    }
}
