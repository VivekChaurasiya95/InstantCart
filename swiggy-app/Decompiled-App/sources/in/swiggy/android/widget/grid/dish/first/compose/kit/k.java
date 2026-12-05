package in.swiggy.android.widget.grid.dish.first.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.c f72200a;

    public k(in.swiggy.android.widget.compose.kit.c cVar) {
        this.f72200a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.f72200a, ((k) obj).f72200a);
    }

    public final int hashCode() {
        in.swiggy.android.widget.compose.kit.c cVar = this.f72200a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public final String toString() {
        return "ValueSaverTooltipAnchorChanged(bounds=" + this.f72200a + ")";
    }
}
