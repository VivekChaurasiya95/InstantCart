package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/compose/screen/host/rh;", "Landroidx/compose/ui/node/y0;", "Lin/swiggy/android/compose/screen/host/uh;", "compose-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class rh extends androidx.compose.ui.node.y0 {
    public final androidx.compose.animation.core.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.c f35533c;

    public rh(androidx.compose.animation.core.i iVar, androidx.compose.ui.c cVar) {
        this.b = iVar;
        this.f35533c = cVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new uh(this.b, this.f35533c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rh)) {
            return false;
        }
        rh rhVar = (rh) obj;
        return rhVar.b.equals(this.b) && rhVar.f35533c.equals(this.f35533c);
    }

    public final int hashCode() {
        return (this.f35533c.hashCode() + (this.b.hashCode() * 31)) * 31;
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        uh uhVar = (uh) pVar;
        uhVar.getClass();
        uhVar.o = this.b;
        uhVar.p = this.f35533c;
    }
}
