package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/d;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/lazy/layout/c;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class d extends androidx.compose.ui.node.y0 {
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.t f3954c;

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new c(this);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 234;
    }

    @Override // androidx.compose.ui.node.y0
    public final /* bridge */ /* synthetic */ void q(androidx.compose.ui.p pVar) {
    }

    public final Object r(ContinuationImpl continuationImpl) {
        kotlinx.coroutines.t tVar = this.f3954c;
        if (tVar == null) {
            tVar = new kotlinx.coroutines.t();
            this.f3954c = tVar;
            c cVar = this.b;
            if (cVar != null && cVar.n) {
                cVar.o = androidx.compose.ui.layout.i0.i(cVar, new androidx.activity.compose.i(15, cVar, cVar.p));
            }
        }
        Object objW = tVar.w(continuationImpl);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : Unit.f87273a;
    }
}
