package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f69998a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f69999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f70000d;

    public y(Function1 function1, Function1 function2, Function1 function3, int i2) {
        function1 = (i2 & 1) != 0 ? new in.swiggy.android.viewmodels.g(18) : function1;
        in.swiggy.android.dosplitbill.presentation.ui.c cVar = new in.swiggy.android.dosplitbill.presentation.ui.c(27);
        function2 = (i2 & 4) != 0 ? new in.swiggy.android.viewmodels.g(19) : function2;
        function3 = (i2 & 8) != 0 ? new in.swiggy.android.viewmodels.g(20) : function3;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        this.f69998a = function1;
        this.b = cVar;
        this.f69999c = function2;
        this.f70000d = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f69998a.equals(yVar.f69998a) && this.b.equals(yVar.b) && this.f69999c.equals(yVar.f69999c) && this.f70000d.equals(yVar.f70000d);
    }

    public final int hashCode() {
        return this.f70000d.hashCode() + androidx.activity.a.b((this.b.hashCode() + (this.f69998a.hashCode() * 31)) * 31, 31, this.f69999c);
    }

    public final String toString() {
        return "ItemEvents(onItemClick=" + this.f69998a + ", onNestedItemClick=" + this.b + ", onSharedViewBoundsChanged=" + this.f69999c + ", onAnchorCaptured=" + this.f70000d + ")";
    }
}
