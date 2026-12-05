package in.swiggy.android.widget.dish.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.c f70934a;

    public o(in.swiggy.android.widget.compose.kit.c cVar) {
        this.f70934a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f70934a, ((o) obj).f70934a);
    }

    public final int hashCode() {
        in.swiggy.android.widget.compose.kit.c cVar = this.f70934a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public final String toString() {
        return "ValueSaverTooltipAnchorChanged(bounds=" + this.f70934a + ")";
    }
}
