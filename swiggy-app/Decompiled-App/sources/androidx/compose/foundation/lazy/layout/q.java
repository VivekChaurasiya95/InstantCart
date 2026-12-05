package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/q;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/lazy/layout/w;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class q extends androidx.compose.ui.node.y0 {
    public final x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.b f4048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Orientation f4049d;

    public q(x xVar, f.b bVar, Orientation orientation) {
        this.b = xVar;
        this.f4048c = bVar;
        this.f4049d = orientation;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        w wVar = new w();
        wVar.o = this.b;
        wVar.p = this.f4048c;
        wVar.q = this.f4049d;
        return wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.b, qVar.b) && Intrinsics.e(this.f4048c, qVar.f4048c) && this.f4049d == qVar.f4049d;
    }

    public final int hashCode() {
        return this.f4049d.hashCode() + defpackage.w.c((this.f4048c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, false);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        w wVar = (w) pVar;
        wVar.o = this.b;
        wVar.p = this.f4048c;
        wVar.q = this.f4049d;
    }
}
