package in.swiggy.android.dls.compose.filterchip.model;

import in.swiggy.android.widget.multisizemxn.item.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends n {
    public final Function1 b;

    public e(Function1 function1) {
        function1.getClass();
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.b, ((e) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Local(logo=" + this.b + ")";
    }
}
