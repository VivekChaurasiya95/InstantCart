package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/l;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/m;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class l extends androidx.compose.ui.node.y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3598c;

    public l(float f2, boolean z, Function1 function1) {
        this.b = f2;
        this.f3598c = z;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        androidx.compose.foundation.layout.internal.a.a("aspectRatio " + f2 + " must be > 0");
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        m mVar = new m();
        mVar.o = this.b;
        mVar.p = this.f3598c;
        return mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        l lVar = obj instanceof l ? (l) obj : null;
        if (lVar != null && this.b == lVar.b) {
            return this.f3598c == ((l) obj).f3598c;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3598c) + (Float.hashCode(this.b) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        m mVar = (m) pVar;
        mVar.o = this.b;
        mVar.p = this.f3598c;
    }
}
