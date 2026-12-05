package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.widget.compose.kit.h0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73392a;
    public final h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f73393c;

    public e(h0 h0Var, String str, Function0 function0) {
        this.f73392a = str;
        this.b = h0Var;
        this.f73393c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f73392a.equals(eVar.f73392a) && this.b == eVar.b && this.f73393c.equals(eVar.f73393c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f73393c.hashCode() + ((this.b.hashCode() + (this.f73392a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalRxDishRevampedToingItemChildSlot(occurrenceId=");
        sb.append(this.f73392a);
        sb.append(", itemSlot=");
        sb.append(this.b);
        sb.append(", currentDirectContext=");
        return x0.o(sb, this.f73393c, ")");
    }
}
